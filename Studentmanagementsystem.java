package constructor;

public class Studentmanagementsystem {
	
	String studentName;
	String studentcollege;
	int studid;
	
	
	public Studentmanagementsystem (String studentName,String studentcollege,int studid) {
		
		this.studentName = studentName;
		this.studentcollege = studentcollege;
		this.studid = studid;
		this.display();
	
	}
	
	void display () {
		 System.out.println(studentName);
		 System.out.println(studentcollege);
		 System.out.println(studid);
	}
	

}
