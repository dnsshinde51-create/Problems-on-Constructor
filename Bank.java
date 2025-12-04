package constructor;

public class Bank {
	
	int bankid;
	int bankcode;
	String bankname;
	String city;
	Long banknumber;
	Long bankpincode;
	
	
	public Bank (int bankid,int bankcode,String bankname,String city,Long banknumber,Long bankpincode) {
		
		this.bankid = bankid;
		this.bankcode = bankcode;
		this.bankname = bankname;
		this.city = city;
		this.banknumber = banknumber;
		this.bankpincode = bankpincode;
		this.display();
	} 
	
	void display() {
		
		System.out.println(bankid);
		System.out.println(bankcode);
		System.out.println(bankname);
		System.out.println(city);
		System.out.println(banknumber);
		System.out.println(bankpincode);
		
	}
	

}
