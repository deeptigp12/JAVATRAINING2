package business;

import domain.ContentItem;

public interface SchedulerStrategy {
    double getScore(ContentItem c, int adjRevenue, int adjEngagement);
}
