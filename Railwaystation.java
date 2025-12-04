package constructor;

public class Railwaystation {
	
	String stationname;
	String stationCity;
	int passengers;
	int totalboggie;
	int totalengine;
	int totalTC;
	int totalstaff;

	public Railwaystation (String stationname, String stationCity, int passengers, int totalboggie, int totalengine, int totalTC,int totalstaff) {

		this.stationname = stationname;
		this.stationCity = stationCity;
		this.passengers = passengers;
		this.totalboggie = totalboggie;
		this.totalengine = totalengine;
		this.totalTC = totalTC;
		this.totalstaff = totalstaff;
		this.display();

	}

	void display() {

		System.out.println(stationname);
		System.out.println(stationCity);
		System.out.println(passengers);
		System.out.println(totalboggie);
		System.out.println(totalengine);
		System.out.println(totalTC);
		System.out.println(totalstaff);
	}


}
