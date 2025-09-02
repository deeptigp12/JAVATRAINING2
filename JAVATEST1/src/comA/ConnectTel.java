package comA;

import java.util.ArrayList;
import java.util.Scanner;

abstract class Plan{
	
	String planname;
	double data;
	int voice;
	double voiceRate;
	double sms;
	double totalCost;
	boolean netflix, prime,hotstar, spotify;
	ArrayList<String> ottList = new ArrayList<>();
	
	public abstract double usage(int minutes, double sms, double data);
	public abstract void planQuote(String planname);
	public abstract void ottRequirement(String planName);
	public abstract String DisplayPlan();

}

class BasicLite extends Plan{
	double total = 0;
	public BasicLite() {
		
		planname = "BasicLite";
		data = 30;
		voice = 100;
		voiceRate = 0.75;
		sms = 0.20;
		netflix = false;
		prime = false;
		hotstar= false;
		spotify = false;
		
	}

	@Override
	public double usage(int minutes, double sms, double data) {
		// TODO Auto-generated method stub
		int mins = Math.max(0, minutes - voice);
		double minrate = mins * voiceRate;
		double smsrate = sms * this.sms;
		double datarate  = Math.max(0, (data - this.data)) * 70;
		double planAmt = 249;
		total = planAmt + minrate + smsrate + datarate;
		return total;
		
	
	}

	@Override
	public void planQuote(String planname) {
		// TODO Auto-generated method stub
		System.out.println("=========BASICLITE=========");
		System.out.println("Data: 1 GB/day (overage: ₹0.70/10 MB) ");
		System.out.println("Voice: 100 mins included, then ₹0.75/min");
		System.out.println("SMS: ₹0.20/SMS");
		System.out.println("OTT: none");
		
	}

	@Override
	public void ottRequirement(String planName) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public String DisplayPlan() {
		// TODO Auto-generated method stub
		return "PLAN: BASIC LITE\nData: " + data + "GB\nVoice minutes: " + voice +"\nTotal cost: ₹" + total + "\nOTT: " + ottList;
	}
}


class Saver30 extends Plan{
	double total = 0;
	public Saver30 () {
		planname = "Saver30";
		data = 45;
		voice = 300;
		voiceRate = 0.75;
		sms = 0.20;
		netflix = false;
		prime = false;
		hotstar= true;
		spotify = false;
		ottList.add("Hotstar");
	}
	
	@Override
	public double usage(int minutes, double sms, double data) {
		// TODO Auto-generated method stub
		
		int mins = Math.max(0, minutes - voice);  
		double minrate = mins * voiceRate;
		double smsrate = sms * this.sms;
		double datarate  = Math.max(0, (data - this.data)) * 70;
		double planAmt = 499;
		total = planAmt + minrate + smsrate + datarate;
		return total;
		
	
	}

	@Override
	public void planQuote(String planname) {
		// TODO Auto-generated method stub
		System.out.println("=========Saver30=========");
		System.out.println("Data: 1.5 GB/day (overage: ₹0.70/10 MB) ");
		System.out.println("Voice: 300 mins included, then ₹0.75/min");
		System.out.println("SMS: 100 free , then ₹0.20/SMS");
		System.out.println("OTT: Hotstar");
	}

	@Override
	public void ottRequirement(String planName) {
		// TODO Auto-generated method stub
		
	}
	
	public String DisplayPlan() {
		// TODO Auto-generated method stub
		return "PLAN: SAVER 30\nData: " + data + "GB\nVoice minutes: " + voice + "\nTotal cost: ₹" + total + "\nOTT: " + ottList;
		
	}
}


class UnlimitedTalk30 extends Plan{
	double total = 0;
	public UnlimitedTalk30 () {
		planname = "UnlimitedTalk30";
		data = 150;
		voice = Integer.MAX_VALUE;
		voiceRate = 0;
		sms = Integer.MAX_VALUE;
		netflix = false;
		prime = false;
		hotstar= false;
		spotify = true;
		ottList.add("Spotify");
	}
	
	@Override
	public double usage(int minutes, double sms, double data) {
		// TODO Auto-generated method stub
		
		int mins = Math.max(0, minutes - voice);  
		double minrate = mins * voiceRate;
		double smsrate = sms * this.sms;
		double datarate  = Math.max(0, (data - this.data)) * 70;
		double planAmt = 650;
		total = planAmt + minrate + smsrate + datarate;
		return total;
		
	
	}

	@Override
	public void planQuote(String planname) {
		// TODO Auto-generated method stub
		System.out.println("=========UnlimitedTalk30=========");
		System.out.println("Data: 5GB/day (overage: ₹0.70/10 MB) ");
		System.out.println("Voice: Unlimited");
		System.out.println("SMS: Unlimited");
		System.out.println("OTT: Spotify");
	}

	@Override
	public void ottRequirement(String planName) {
		// TODO Auto-generated method stub
		
	}
	
	public String DisplayPlan() {
		// TODO Auto-generated method stub
		return "PLAN: UNLIMITEDTALK 30\nData: " + data + "GB\nVoice minutes: " + voice + "\nTotal cost: ₹" + total + "\nOTT: " + ottList;
		
	}
}


class DataMax20 extends Plan{
	double total = 0;
	public DataMax20 () {
		planname = "DataMax20";
		data = Integer.MAX_VALUE;
		voice = 100;
		voiceRate = 0.75;
		sms = Integer.MAX_VALUE;
		netflix = false;
		prime = false;
		hotstar= true;
		spotify = false;
		ottList.add("Hotstar");
	}
	
	@Override
	public double usage(int minutes, double sms, double data) {
		// TODO Auto-generated method stub
		
		int mins = Math.max(0, minutes - voice);  
		double minrate = mins * voiceRate;
		double smsrate = sms * this.sms;
		double datarate  = Math.max(0, (data - this.data)) * 70;
		double planAmt = 749;
		total = planAmt + minrate + smsrate + datarate;
		return total;
		
	
	}

	@Override
	public void planQuote(String planname) {
		// TODO Auto-generated method stub
		System.out.println("=========DataMax20=========");
		System.out.println("Data:Unlimited ");
		System.out.println("Voice: 100 mins included , then ₹0.75/min");
		System.out.println("SMS: Unlimited");
		System.out.println("OTT: Hotstar");
	}

	@Override
	public void ottRequirement(String planName) {
		// TODO Auto-generated method stub
		
	}
	
	public String DisplayPlan() {
		// TODO Auto-generated method stub
		return "PLAN: DATAMAX20 30\nData: " + data + "GB\nVoice minutes: " + voice + "\nTotal cost: ₹" + total + "\nOTT: " + ottList;
		
	}
}



class StudentStream56 extends Plan{
	double total = 0;
	public StudentStream56 () {
		planname = "StudentStream56";
		data = 60;
		voice = 300;
		voiceRate = 0.75;
		sms = 200;
		netflix = false;
		prime = false;
		hotstar= false;
		spotify = true;
		ottList.add("Spotify");
	}
	
	@Override
	public double usage(int minutes, double sms, double data) {
		// TODO Auto-generated method stub
		
		int mins = Math.max(0, minutes - voice);  
		double minrate = mins * voiceRate;
		double smsrate = sms * this.sms;
		double datarate  = Math.max(0, (data - this.data)) * 70;
		double planAmt = 435;
		total = planAmt + minrate + smsrate + datarate;
		return total;
		
	
	}

	@Override
	public void planQuote(String planname) {
		// TODO Auto-generated method stub
		System.out.println("=======StudentStream56=========");
		System.out.println("Data:2GB/day ");
		System.out.println("Voice: 300 mins included , then ₹0.75/min");
		System.out.println("SMS: 200 free");
		System.out.println("OTT: Spotify");
	}

	@Override
	public void ottRequirement(String planName) {
		// TODO Auto-generated method stub
		
	}
	
	public String DisplayPlan() {
		// TODO Auto-generated method stub
		return "PLAN: StudentStream56 30\nData: " + data + "GB\nVoice minutes: " + voice + "\nTotal cost: ₹" + total + "\nOTT: " + ottList;
		
	}
}

public class ConnectTel {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		System.out.println("====CONNECT TEL=====\n");
		int ch1,ch2;
		int mins = 0, count = 0;
		double stotal = 0;
		double btotal;
		BasicLite b = new BasicLite();
		Saver30 s = new Saver30();
		UnlimitedTalk30 ud = new UnlimitedTalk30();
		DataMax20 dm = new DataMax20();
		StudentStream56 ss = new StudentStream56();
		double data = 0;
		String ott;
		
		do {
			 System.out.println("1) Display All Plans");
			 System.out.println("2) Choose Plan by Specifying Details");
			 System.out.println("3) Best Recommended Plan");
			 System.out.println("4) Optimal Plan With OTT consideration");
             System.out.println("5) Exit");
             ch1 = sc.nextInt();

             double usage = 0;
             
             if(ch1 == 1) {
            	b.planQuote("basiclite");
 				s.planQuote("saver30");
 				ud.planQuote("unlimitedtalk30");
 				dm.planQuote("datamax20");
 				ss.planQuote("studentstream56");
 				
            	 
             }
			 if(ch1 == 2) {
            	 
            	 System.out.println("==========\n");
            	 System.out.println("1.Enter how much voice minutes you require:");
            	 mins = sc.nextInt();
            	 System.out.println("2.Enter SMS count:");
            	 count = sc.nextInt();
            	 System.out.println("3.Enter data usage (in MB):");
            	 usage = sc.nextDouble();
            	 System.out.println("4.Which OTT do u require? (Netflix/Prime/Hotstar/Spotify/None");
            	 ott = sc.next();
            	 
             }
             
             if(ch1 == 3) {
            	 
            	 // b = new BasicLite();
            	 //Saver30 s = new Saver30();
            	 btotal = b.usage(mins, count, usage);
            	 stotal = s.usage(mins, count, usage);
            	 if(btotal < stotal ) {
            		 System.out.println("BASIC LITE IS BETTER PLAN");
            		 System.out.println(b.DisplayPlan());
            		
            	 }
            	 else {
            		 System.out.println("SAVER 30 IS BETTER PLAN");;
            		 System.out.println(s.DisplayPlan());
            	 }
            	 
             }
             
             if(ch1 == 4) {
            	
                	// BasicLite b = new BasicLite();
                	 //Saver30 s = new Saver30();
                	 ArrayList<Plan> plans = new ArrayList<>();
                	 plans.add(b);
                	 plans.add(s);
                	 
                	 System.out.println("Enter your OTT requirement (Netflix/Prime/Hotstar/Spotify/None):");
                	 String req = sc.next();
                	 
                	 for(Plan p : plans) {
                		 if(p.ottList.contains(req)) {
                			 double cost = p.usage(mins, count, usage);
                			 System.out.println("Plan " + p.planname + " matches OTT and costs" + cost);
                		 }
                	 }

             }
		}while(ch1!=5);
		

	}

}
