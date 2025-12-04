package constructor;

public class Home {
	
	int homenumber;
	int buildingno;
	int wingno;
	String city;
	String address;
	
	
	public Home (int homenumber,int buildingno,int wingno,String city,String address) {
		 
		this.homenumber = homenumber;
		this.buildingno = buildingno;
		this.wingno = wingno;
		this.city = city;
		this.address = address;
		this.display();
	}
	 void display() {
		 System.out.println(homenumber);
		 System.out.println(buildingno);
		 System.out.println(wingno);
		 System.out.println(city);
		 System.out.println(address);
	 }

}
