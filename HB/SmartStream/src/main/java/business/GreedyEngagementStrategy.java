package business;

import domain.ContentItem;

public class GreedyEngagementStrategy implements SchedulerStrategy {
    @Override
    public double getScore(ContentItem c, int adjRevenue, int adjEngagement) {
        return adjEngagement;
    }
}
