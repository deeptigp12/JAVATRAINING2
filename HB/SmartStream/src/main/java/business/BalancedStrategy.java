package business;

import domain.ContentItem;

public class BalancedStrategy implements SchedulerStrategy {
    @Override
    public double getScore(ContentItem c, int adjRevenue, int adjEngagement) {
        return ScoringHelper.getBalancedScore(adjRevenue, adjEngagement);    }
}
