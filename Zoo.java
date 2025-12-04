package constructor;

public class Zoo {
	
	int totalanimals;
	String zooname;
	String zoocity;
	String zooaddres;
	int totallion;
	int totaltiger;

	
	public Zoo (int totalanimals,String zooname,String zoocity,String zooaddres,int totallion,int totaltiger) {
		
		this.totalanimals = totalanimals;
		this.zooname = zooname;
		this.zoocity = zoocity;
		this.zooaddres = zooaddres;
		this.totallion = totallion;
		this.totaltiger = totaltiger;
		this.display();
	}
	
	void display () {
		System.out.println(totalanimals);
		System.out.println(zooname);
		System.out.println(zoocity);
		System.out.println(zooaddres);
		System.out.println(totallion);
		System.out.println(totaltiger);
		
	}
	
}
