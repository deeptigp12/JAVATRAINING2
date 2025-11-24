// File: SchedulerDemo.java
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;  // direct import

public class Sched1 {
    // ----- ENUMS -----
    enum Monetization { SUBSCRIPTION, AD, PPV }
    enum OrderingMode { REVENUE, ENGAGEMENT, BALANCED }

    // ----- CUSTOM EXCEPTIONS -----
    static class SchedulingException extends Exception {
        public SchedulingException(String msg) { super(msg); }
    }
    static class ContentNotInWindowException extends SchedulingException {
        public ContentNotInWindowException(String msg) { super(msg); }
    }

    // ----- MODEL CLASSES -----
    static class ContentItem {
        private final String id;
        private final String title;
        private final String genre;
        private final Monetization monetization;
        private final double revenuePerAir;
        private final double engagementScore;
        private final int startDay;
        private final int endDay;

        public ContentItem(String id, String title, String genre,
                           Monetization monetization, double revenuePerAir,
                           double engagementScore, int startDay, int endDay) {
            this.id = id;
            this.title = title;
            this.genre = genre;
            this.monetization = monetization;
            this.revenuePerAir = revenuePerAir;
            this.engagementScore = engagementScore;
            this.startDay = startDay;
            this.endDay = endDay;
        }

        public String getId() { return id; }
        public String getTitle() { return title; }
        public String getGenre() { return genre; }
        public Monetization getMonetization() { return monetization; }
        public double getRevenuePerAir() { return revenuePerAir; }
        public double getEngagementScore() { return engagementScore; }
        public int getStartDay() { return startDay; }
        public int getEndDay() { return endDay; }

        @Override
        public String toString() {
            return String.format("%s(%s, %s, $%.1f, e=%.1f, window=%d-%d)",
                    id, title, genre, revenuePerAir, engagementScore, startDay, endDay);
        }
    }

    static class Schedule {
        private final int day;
        private final List<ContentItem> slots = new ArrayList<>();

        public Schedule(int day) { this.day = day; }
        public int getDay() { return day; }
        public List<ContentItem> getSlots() { return Collections.unmodifiableList(slots); }
        public void addSlot(ContentItem item) { slots.add(item); }
    }

    static class Report {
        private final Map<Integer, Schedule> schedules = new LinkedHashMap<>();
        private final List<ContentItem> rejected = new ArrayList<>();
        public void addSchedule(Schedule s) { schedules.put(s.getDay(), s); }
        public void addRejected(ContentItem c) { rejected.add(c); }
        public Map<Integer, Schedule> getSchedules() { return schedules; }
        public List<ContentItem> getRejected() { return rejected; }
    }

    // ----- GENERIC REPOSITORY -----
    static class Repository<T> {
        private final List<T> items = new ArrayList<>();
        public void add(T t) { items.add(t); }
        public List<T> findAll() { return Collections.unmodifiableList(items); }
    }

    // ----- HELPERS -----
    static class Scoring {
        private final OrderingMode orderingMode;
        public Scoring(OrderingMode mode) { this.orderingMode = mode; }
        public double score(ContentItem item) {
            switch (orderingMode) {
                case REVENUE: return item.getRevenuePerAir();
                case ENGAGEMENT: return item.getEngagementScore();
                case BALANCED:
                default: return item.getRevenuePerAir() * 0.6 + item.getEngagementScore() * 0.4;
            }
        }
    }

    static class ReportBuilder {
        public static void printReport(Report report) {
            System.out.println("=== WEEKLY SCHEDULE REPORT ===");
            double weeklyRevenue = 0;
            double weeklyEngagement = 0;
            Map<String, Integer> totalRuns = new HashMap<>();

            for (Map.Entry<Integer, Schedule> e : report.getSchedules().entrySet()) {
                int day = e.getKey();
                Schedule s = e.getValue();
                System.out.println("\nDay " + day + " schedule:");
                int idx = 1;
                double dayRevenue = 0;
                double dayEng = 0;
                for (ContentItem ci : s.getSlots()) {
                    System.out.printf("  Slot %2d: %s (rev=%.1f, eng=%.1f)\n",
                            idx++, ci.getId(), ci.getRevenuePerAir(), ci.getEngagementScore());
                    dayRevenue += ci.getRevenuePerAir();
                    dayEng += ci.getEngagementScore();
                    totalRuns.merge(ci.getId(), 1, Integer::sum);
                }
                System.out.printf("  Day %d totals -> Revenue: %.1f | Engagement: %.1f | Items: %d\n",
                        day, dayRevenue, dayEng, s.getSlots().size());
                weeklyRevenue += dayRevenue;
                weeklyEngagement += dayEng;
            }

            System.out.println("\nWeekly Totals:");
            System.out.printf("  Revenue: %.1f  | Engagement: %.1f\n", weeklyRevenue, weeklyEngagement);
            System.out.println("\nRun counts per item:");
            totalRuns.entrySet().stream()
                    .sorted(Map.Entry.comparingByKey())
                    .forEach(pe -> System.out.printf("  %s -> %d\n", pe.getKey(), pe.getValue()));

            if (!report.getRejected().isEmpty()) {
                System.out.println("\nRejected items:");
                report.getRejected().forEach(ci -> System.out.println("  " + ci));
            } else {
                System.out.println("\nNo rejected items.");
            }
            System.out.println("\n=== END REPORT ===");
        }
    }

    // ----- STRATEGY INTERFACE -----
    interface SchedulerStrategy {
        Schedule scheduleDay(int day,
                             List<ContentItem> catalog,
                             int slotsPerDay,
                             Map<String, Integer> runCounts,
                             Map<String, Integer> genreCaps,
                             Map<String, Integer> genreCounts) throws SchedulingException;
    }

    // ----- STRATEGIES -----
    static class GreedyRevenueStrategy implements SchedulerStrategy {
        private final Scoring scoring;
        private final int perItemDailyCap;

        public GreedyRevenueStrategy(OrderingMode mode, int perItemDailyCap) {
            this.scoring = new Scoring(mode);
            this.perItemDailyCap = perItemDailyCap;
        }

        @Override
        public Schedule scheduleDay(int day, List<ContentItem> catalog, int slotsPerDay,
                                    Map<String, Integer> runCounts, Map<String, Integer> genreCaps,
                                    Map<String, Integer> genreCounts) throws SchedulingException {
            Schedule schedule = new Schedule(day);

            List<ContentItem> candidates = catalog.stream()
                    .filter(ci -> ci.getStartDay() <= day && ci.getEndDay() >= day)
                    .collect(Collectors.toList());

            if (candidates.isEmpty()) {
                throw new ContentNotInWindowException("No content for day " + day);
            }

            candidates.sort(Comparator.comparingDouble(scoring::score).reversed());

            Map<String, Integer> perItemDailyRuns = new HashMap<>();

            for (ContentItem ci : candidates) {
                if (schedule.getSlots().size() >= slotsPerDay) break;

                int gcap = genreCaps.getOrDefault(ci.getGenre(), Integer.MAX_VALUE);
                int gcount = genreCounts.getOrDefault(ci.getGenre(), 0);
                if (gcount >= gcap) continue;

                int itemRuns = perItemDailyRuns.getOrDefault(ci.getId(), 0);
                if (itemRuns >= perItemDailyCap) continue;

                schedule.addSlot(ci);
                perItemDailyRuns.merge(ci.getId(), 1, Integer::sum);
                genreCounts.merge(ci.getGenre(), 1, Integer::sum);
                runCounts.merge(ci.getId(), 1, Integer::sum);
            }

            return schedule;
        }
    }

    static class BalancedStrategy implements SchedulerStrategy {
        private final Scoring scoring;
        public BalancedStrategy(OrderingMode mode) { this.scoring = new Scoring(mode); }

        @Override
        public Schedule scheduleDay(int day, List<ContentItem> catalog, int slotsPerDay,
                                    Map<String, Integer> runCounts, Map<String, Integer> genreCaps,
                                    Map<String, Integer> genreCounts) {
            Schedule schedule = new Schedule(day);

            List<ContentItem> picked = catalog.stream()
                    .filter(ci -> ci.getStartDay() <= day && ci.getEndDay() >= day)
                    .filter(ci -> genreCounts.getOrDefault(ci.getGenre(), 0) < genreCaps.getOrDefault(ci.getGenre(), Integer.MAX_VALUE))
                    .sorted(Comparator.comparingDouble(scoring::score).reversed())
                    .limit(slotsPerDay)
                    .collect(Collectors.toList());

            for (ContentItem ci : picked) {
                schedule.addSlot(ci);
                genreCounts.merge(ci.getGenre(), 1, Integer::sum);
                runCounts.merge(ci.getId(), 1, Integer::sum);
            }

            return schedule;
        }
    }

    // ----- MAIN -----
    public static void main(String[] args) {
        // Use Repository instead of Arrays.asList
        Repository<ContentItem> repo = new Repository<>();
        repo.add(new ContentItem("C1", "MorningNews", "News", Monetization.SUBSCRIPTION, 100.0, 50.0, 1, 5));
        repo.add(new ContentItem("C2", "SportsHour", "Sports", Monetization.AD, 180.0, 90.0, 1, 5));
        repo.add(new ContentItem("C3", "MovieA", "Drama", Monetization.PPV, 300.0, 85.0, 3, 5));
        repo.add(new ContentItem("C4", "Cartoon", "Kids", Monetization.AD, 80.0, 95.0, 1, 5));
        repo.add(new ContentItem("C5", "MusicBlast", "Music", Monetization.AD, 120.0, 80.0, 2, 5));
        repo.add(new ContentItem("C6", "DocSeries", "Documentary", Monetization.SUBSCRIPTION, 90.0, 70.0, 1, 4));
        repo.add(new ContentItem("C7", "ComedyShow", "Comedy", Monetization.AD, 160.0, 88.0, 1, 5));
        repo.add(new ContentItem("C8", "RealityX", "Reality", Monetization.AD, 110.0, 60.0, 2, 5));
        repo.add(new ContentItem("C9", "MovieB", "Drama", Monetization.PPV, 320.0, 78.0, 4, 5));
        repo.add(new ContentItem("C10", "LateTalk", "Talk", Monetization.SUBSCRIPTION, 70.0, 52.0, 1, 5));

        List<ContentItem> catalog = repo.findAll();

        final int DAYS = 5;
        final int SLOTS_PER_DAY = 10;
        Map<String, Integer> genreCapsBase = new HashMap<>();
        genreCapsBase.put("Drama", 3);
        genreCapsBase.put("Kids", 2);
        genreCapsBase.put("News", 2);
        genreCapsBase.put("Sports", 2);
        genreCapsBase.put("Music", 2);

        Map<String, Integer> runCounts = new HashMap<>();

        SchedulerStrategy strategy = new GreedyRevenueStrategy(OrderingMode.REVENUE, 2);
        Report report = new Report();

        for (int day = 1; day <= DAYS; day++) {
            Map<String, Integer> genreCounts = new HashMap<>();
            try {
                Schedule s = strategy.scheduleDay(day, catalog, SLOTS_PER_DAY, runCounts, genreCapsBase, genreCounts);
                report.addSchedule(s);
            } catch (Exception ex) {
                System.out.println("Error on day " + day + ": " + ex.getMessage());
            }
        }

        // rejected items
        Set<String> ranIds = runCounts.keySet();
        for (ContentItem ci : catalog) {
            boolean availableSomeDay = IntStream.rangeClosed(1, DAYS)
                    .anyMatch(d -> ci.getStartDay() <= d && ci.getEndDay() >= d);
            if (availableSomeDay && !ranIds.contains(ci.getId())) report.addRejected(ci);
        }

        ReportBuilder.printReport(report);
    }
}
