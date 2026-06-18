package inheritance;

public class Student extends Person {
	String rollno;
	
	public void studentDetailsInfo() {
		System.out.println(this.rollno);
	}
	public static void main(String[] args) {
		Student s = new Student();
		
		s.name = "Baji";
		s.age = 22;
		s.rollno = "23bq5a5412";
		
		s.display();
		s.studentDetailsInfo();

	}

}
