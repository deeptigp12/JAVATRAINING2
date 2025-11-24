package business;

import domain.ContentItem;

public class GreedyRevenueStrategy implements SchedulerStrategy {
    @Override
    public double getScore(ContentItem c, int adjRevenue, int adjEngagement) {
        return adjRevenue;
    }
}
