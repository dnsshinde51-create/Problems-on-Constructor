package constructor;

public class School {
	
	int schoolid;
	String schoolname;
	String schoolcity;
	long schoolnumber;
	int schoolstaff;
	int schoolclasses;
	
	
	public School (int schoolid,String schoolname,String schoolcity,long schoolnumber,int schoolstaff,int schoolclasses) { 
		
		this.schoolid = schoolid;
		this.schoolname = schoolname;
		this.schoolcity = schoolcity;
		this.schoolnumber = schoolnumber;
		this.schoolstaff = schoolstaff;
		this.schoolclasses = schoolclasses;
		this.display();
	}
	
	void display() {
		System.out.println(schoolid);
		System.out.println(schoolname);
		System.out.println(schoolcity);
		System.out.println(schoolnumber);
		System.out.println(schoolstaff);
		System.out.println(schoolclasses);
	}

}
