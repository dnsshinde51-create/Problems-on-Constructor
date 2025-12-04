package constructor;

public class Hospital {

	String hospitalname;
	String hospitalCity;
	int patients;
	int totalbeds;
	int totalward;
	int totalOPD;
	int totalstaff;

	public Hospital(String hospitalname, String hospitalCity, int patients, int totalbeds, int totalward, int totalOPD,
			int totalstaff) {

		this.hospitalname = hospitalname;
		this.hospitalCity = hospitalCity;
		this.patients = patients;
		this.totalbeds = totalbeds;
		this.totalward = totalward;
		this.totalOPD = totalOPD;
		this.totalstaff = totalstaff;
		this.display();

	}

	void display() {

		System.out.println(hospitalname);
		System.out.println(hospitalCity);
		System.out.println(patients);
		System.out.println(totalbeds);
		System.out.println(totalward);
		System.out.println(totalOPD);
		System.out.println(totalstaff);
	}

}
