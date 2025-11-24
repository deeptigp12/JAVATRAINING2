package app;

import domain.ContentItem;
import domain.MonetizationType;
import business.*;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class SmartStreamApp {
    public static void main(String[] args) {
        List<ContentItem> catalog = Arrays.asList(
                new ContentItem("C1", "Blockbuster Movie", 120, MonetizationType.SUBSCRIPTION, 200, 95, true, 1, 3, 2, "Movie"),
                new ContentItem("C2", "Sports Match (Live)", 180, MonetizationType.PPV, 400, 90, true, 2, 2, 1, "Sports"),
                new ContentItem("C3", "Original Series Ep1", 45, MonetizationType.SUBSCRIPTION, 150, 85, true, 1, 5, 2, "Original"),
                new ContentItem("C4", "Kids Cartoon Hour", 60, MonetizationType.AD, 60, 70, false, 1, 5, 5, "Kids"),
                new ContentItem("C5", "Music Concert Special", 90, MonetizationType.PPV, 300, 88, true, 4, 5, 1, "Music"),
                new ContentItem("C6", "Regional Drama", 60, MonetizationType.AD, 80, 75, false, 1, 5, 3, "Drama"),
                new ContentItem("C7", "Documentary Feature", 75, MonetizationType.SUBSCRIPTION, 120, 78, true, 2, 5, 2, "Documentary"),
                new ContentItem("C8", "Stand-up Comedy Night", 60, MonetizationType.AD, 90, 82, false, 3, 5, 2, "Comedy"),
                new ContentItem("C9", "Originals: Ep2", 45, MonetizationType.SUBSCRIPTION, 160, 86, true, 2, 5, 2, "Original"),
                new ContentItem("C10", "Regional Music Show", 45, MonetizationType.AD, 70, 72, false, 1, 5, 3, "Music")
        );

        SchedulerStrategy strategy = new GreedyRevenueStrategy(); // Change strategy here to switch ordering
        Scheduler scheduler = new Scheduler(catalog, strategy);

        Map<Integer, Scheduler.ScheduleDay> schedule = scheduler.runSchedule();

        System.out.println("=== SmartStream Scheduling Report ===\n\n");
        int weekRevenue = 0, weekEngagement = 0;

        for (int day = 1; day <= 5; day++) {
            Scheduler.ScheduleDay sch = schedule.get(day);
            String label = "Day " + day;
            if (day == 2) label += " (Saturday, Prime-Time rules active)";
            else if (day == 3) label += " (Sunday)";
            else label += " (Weekday)";

            System.out.printf("%s:%nScheduled: %s%nTotal Revenue = \u20B9%d Total Engagement = %d%n\n",
                    label,
                    sch.scheduled.stream().map(ContentItem::getId).collect(Collectors.toList()),
                    sch.totalRevenue,
                    sch.totalEngagement);

            weekRevenue += sch.totalRevenue;
            weekEngagement += sch.totalEngagement;
        }

        System.out.println("-------------------------------------");
        System.out.printf("WEEKLY TOTALS \n\tTotal Revenue = \u20B9%d Total Engagement = %d%n\n",
                weekRevenue, weekEngagement);

        System.out.println("======MISSED CONTENT======\n");
        Map<String, Integer> runCounts = scheduler.getGlobalRunCounts();

        boolean anyMissed = false;
        for (ContentItem c : catalog) {
            int runs = runCounts.getOrDefault(c.getId(), 0);
            if (runs < c.getMaxRuns()) {
                System.out.printf("- %s (%s) only scheduled %d time(s) (MaxRuns=%d)%n",
                        c.getId(), c.getTitle(), runs, c.getMaxRuns());
                anyMissed = true;
            }
        }
        if (!anyMissed) {
            System.out.println("\t\tThere is no missed content\n");
        }

        System.out.println("=====REJECTED CONTENT=====\n");
        List<Scheduler.RejectedItem> rejected = scheduler.getRejected();
        if (rejected.isEmpty()) {
            System.out.println("\t\tThere is no rejected content\n");
        } else {
            for (Scheduler.RejectedItem rej : rejected) {
                System.out.printf("- %s rejected on Day %d: %s%n", rej.contentId, rej.day, rej.reason);
            }
        }

    }
}
