package business;

import domain.ContentItem;
import domain.MonetizationType;

public class ScoringHelper {
    // Constants for prime and kids time slots (index-based)
    static final int PRIME_START = 19, PRIME_END = 22, KIDS_START = 9, KIDS_END = 15;

    public static int clamp(int val, int min, int max) {
        return Math.max(min, Math.min(max, val));
    }

    public static boolean isWeekend(int day) {
        return day == 2 || day == 3;  // Saturday (2), Sunday (3)
    }

    public static boolean isPrimeTime(int slotIndex) {
        // slots 4 to 6 (0-based) representing prime time
        return slotIndex >= 4 && slotIndex <= 6;
    }

    public static boolean isKidsHour(int slotIndex) {
        // slots 0 to 3 (0-based) representing kids hour
        return slotIndex >= 0 && slotIndex <= 3;
    }

    public static int[] calculateAdjusted(ContentItem c, int day, int slotIdx, boolean isWeekend, boolean isPrime, boolean isKids) {
        int revenue = c.getBaseRevenue();
        int engagement = c.getBaseEngagement();

        if ("Kids".equals(c.getGenre()) && isKids) engagement = clamp(engagement + 10, 0, 100);
        if (c.getMonetization() == MonetizationType.PPV && isPrime) revenue = (int) Math.round(revenue * 1.25);
        if (isWeekend) {
            engagement = clamp(engagement + 8, 0, 100);
            if (c.getMonetization() == MonetizationType.PPV) revenue = (int) Math.round(revenue * 1.15);
        }
        return new int[] { revenue, engagement };
    }

    public static double getBalancedScore(int revenue, int engagement) {
        return 0.6 * revenue + 0.4 * engagement;
    }
}
