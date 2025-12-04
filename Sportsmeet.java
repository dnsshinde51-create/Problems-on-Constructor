package constructor;

public class Sportsmeet {
	
	int sportscount;
	int players;
	String venue;
	int totalground;
	int totalboys;
	int totalgirls;
	int totalevents;
	
	public Sportsmeet (int sportscount,int players,String venue,int totalground,int totalboys,int totalgirls,int totalevents) {
		
		
		this.sportscount = sportscount;
		this.players = players;
		this.venue = venue;
		this.totalground = totalground;
		this.totalboys = totalboys;
		this.totalgirls = totalgirls;
		this.totalevents = totalevents;
		this.display();
	}
	
	void display () {
		System.out.println(sportscount);
		System.out.println(players);
		System.out.println(venue);
		System.out.println(totalground);
		System.out.println(totalboys);
		System.out.println(totalevents);
		System.out.println(totalgirls);
		
	}

}
