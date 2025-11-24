package business;

import domain.ContentItem;
import domain.MonetizationType;

import java.util.*;
import java.util.stream.Collectors;

public class Scheduler {

    private final List<ContentItem> catalog;
    private final Map<String, Integer> runsLeft = new HashMap<>();
    private final SchedulerStrategy strategy;

    private final List<RejectedItem> rejected = new ArrayList<>();
    private static final int DAYS = 5;
    private static final int SLOTS = 10;
    private static final int GENRE_CAP = 4;

    public static class ScheduleDay {
        public List<ContentItem> scheduled = new ArrayList<>();
        public int totalRevenue = 0;
        public int totalEngagement = 0;
        public Map<String, Integer> genreCount = new HashMap<>();
        public List<String> notes = new ArrayList<>();
    }

    public static class RejectedItem {
        public String contentId;
        public int day;
        public String reason;

        public RejectedItem(String contentId, int day, String reason) {
            this.contentId = contentId;
            this.day = day;
            this.reason = reason;
        }
    }

    public Scheduler(List<ContentItem> catalog, SchedulerStrategy strategy) {
        this.catalog = catalog;
        this.strategy = strategy;

        // Initialize runsLeft with each content's maxRuns from input
        for (ContentItem c : catalog) {
            runsLeft.put(c.getId(), c.getMaxRuns());
        }
    }

    public Map<Integer, ScheduleDay> runSchedule() {
        Map<Integer, ScheduleDay> schedule = new LinkedHashMap<>();
        rejected.clear();

        for (int day = 1; day <= DAYS; day++) {
            final int currentDay = day;
            ScheduleDay schDay = new ScheduleDay();

            LinkedList<String> recentlyScheduled = new LinkedList<>();

            for (int slot = 0; slot < SLOTS; slot++) {
                final int currentSlot = slot;

                // Filter content available for scheduling this slot
                List<ContentItem> filtered = catalog.stream().filter(c -> {
                    if (currentDay < c.getWindowStart() || currentDay > c.getWindowEnd()) return false;
                    if (runsLeft.getOrDefault(c.getId(), 0) <= 0) return false;
                    int gcnt = schDay.genreCount.getOrDefault(c.getGenre(), 0);
                    if (gcnt >= GENRE_CAP) return false;
                    if (recentlyScheduled.contains(c.getId())) return false;  // avoid immediate repeats
                    return true;
                }).collect(Collectors.toList());

                // Relax avoid repeats constraint if no eligible content found
                if (filtered.isEmpty()){
                    filtered = catalog.stream().filter(c -> {
                        if (currentDay < c.getWindowStart() || currentDay > c.getWindowEnd()) return false;
                        if (runsLeft.getOrDefault(c.getId(), 0) <= 0) return false;
                        int gcnt = schDay.genreCount.getOrDefault(c.getGenre(), 0);
                        if (gcnt >= GENRE_CAP) return false;
                        return true;
                    }).collect(Collectors.toList());
                }

                if (filtered.isEmpty()) {
                    schDay.notes.add("Slot " + currentSlot + " empty (no eligible content)");
                    continue;
                }

                boolean isWeekend = ScoringHelper.isWeekend(currentDay);
                boolean isPrime = ScoringHelper.isPrimeTime(currentSlot);
                boolean isKidsHr = ScoringHelper.isKidsHour(currentSlot);

                Optional<ContentItem> pick = filtered.stream()
                        .max(Comparator.comparingDouble(c -> {
                            int[] adj = ScoringHelper.calculateAdjusted(c, currentDay, currentSlot, isWeekend, isPrime, isKidsHr);
                            return strategy.getScore(c, adj[0], adj[1]);
                        }));

                if (pick.isPresent()) {
                    ContentItem candidate = pick.get();
                    int[] adj = ScoringHelper.calculateAdjusted(candidate, currentDay, currentSlot, isWeekend, isPrime, isKidsHr);

                    schDay.scheduled.add(candidate);
                    schDay.totalRevenue += adj[0];
                    schDay.totalEngagement += adj[1];
                    schDay.genreCount.put(candidate.getGenre(), schDay.genreCount.getOrDefault(candidate.getGenre(), 0) + 1);
                    runsLeft.put(candidate.getId(), runsLeft.get(candidate.getId()) - 1);

                    recentlyScheduled.add(candidate.getId());
                    if (recentlyScheduled.size() > 3) {
                        recentlyScheduled.removeFirst();
                    }

                } else {

                }
            }

            schedule.put(currentDay, schDay);
        }
        return schedule;
    }

    public List<RejectedItem> getRejected() {
        return rejected;
    }

    public Map<String, Integer> getGlobalRunCounts() {
        Map<String, Integer> globalRuns = new HashMap<>();

        // Create mapping contentId -> ContentItem for maxRuns lookup
        Map<String, ContentItem> contentById = catalog.stream()
                .collect(Collectors.toMap(ContentItem::getId, c -> c));

        for (Map.Entry<String, Integer> e : runsLeft.entrySet()) {
            String contentId = e.getKey();
            int runsLeftForContent = e.getValue();
            ContentItem content = contentById.get(contentId);
            if (content != null) {
                int maxRuns = content.getMaxRuns();
                int runsUsed = maxRuns - runsLeftForContent;
                globalRuns.put(contentId, runsUsed);
            }
        }
        return globalRuns;
    }

}
