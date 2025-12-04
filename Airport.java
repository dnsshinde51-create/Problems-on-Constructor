package constructor;

public class Airport {

	int totalplanes;
	int totalpassengers;
	String planename;
	String planetime;
	String pilotname;
	int totalairhostes;

	public Airport(int totalplanes, int totalpassengers, String planename, String planetime, String pilotname,
			int totalairhostes) {

		this.totalplanes = totalplanes;
		this.totalpassengers = totalpassengers;
		this.planename = planename;
		this.planetime = planetime;
		this.pilotname = pilotname;
		this.totalairhostes = totalairhostes;
		this.display();
	}

	void display() {

		System.out.println(totalplanes);
		System.out.println(totalpassengers);
		System.out.println(planename);
		System.out.println(planetime);
		System.out.println(pilotname);
		System.out.println(totalairhostes);

	}

}
