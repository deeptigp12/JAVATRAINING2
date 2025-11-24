package domain;

public class ContentItem {
	 	private final String id, title, genre;
	    private final int duration, maxRuns, baseRevenue, baseEngagement;
	    private final MonetizationType monetization;
	    private final boolean premium;
	    private final int windowStart, windowEnd;
	    
	    
	    public ContentItem(String id, String title, int duration, MonetizationType monetization,
                int baseRevenue, int baseEngagement, boolean premium, int windowStart,
                int windowEnd, int maxRuns, String genre) {
	    	
	    	this.id = id; 
	    	this.title = title; 
	    	this.duration = duration;
	    	this.monetization = monetization;
	    	this.baseRevenue = baseRevenue;
	    	this.baseEngagement = baseEngagement; 
	    	this.premium = premium;
	    	this.windowStart = windowStart;
	    	this.windowEnd = windowEnd;
	    	this.maxRuns = maxRuns; 
	    	this.genre = genre;
}


		public String getId() {
			return id;
		}


		public String getTitle() {
			return title;
		}


		public String getGenre() {
			return genre;
		}


		public int getDuration() {
			return duration;
		}


		public int getMaxRuns() {
			return maxRuns;
		}


		public int getBaseRevenue() {
			return baseRevenue;
		}


		public int getBaseEngagement() {
			return baseEngagement;
		}


		public MonetizationType getMonetization() {
			return monetization;
		}


		public boolean isPremium() {
			return premium;
		}


		public int getWindowStart() {
			return windowStart;
		}


		public int getWindowEnd() {
			return windowEnd;
		}
		
		
	    
	    
}
