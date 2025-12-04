package constructor;

public class Vehicle {
	
	int vehicleid;
	int vehicleno;
	String vehiclename;
	String vehicleowner;
	String vehicleRTO;
	String vehiclecity;
	
	public Vehicle (int vehicleid,int vehicleno,String vehiclename,String vehicleowner,String vehicleRTO,String vehiclecity) {
	
		this.vehicleid = vehicleid;
		this.vehicleno = vehicleno;
		this.vehiclename = vehiclename;
		this.vehicleowner = vehicleowner;
		this.vehicleRTO = vehicleRTO;
		this.vehiclecity = vehiclecity;
		this.display();
	}
	
	void display() {
		
		System.out.println(vehicleid);
		System.out.println(vehicleno);
		System.out.println(vehiclename);
		System.out.println(vehicleowner);
		System.out.println(vehicleRTO);
		System.out.println(vehiclecity);
	}
}
