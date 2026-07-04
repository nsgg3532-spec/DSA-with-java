package OOps.ProjectsUsingOOps;

public class Student_Management_System {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		StudentManagement s1 = new StudentManagement("Rahul Singh",72,55);
		s1.displayDetails();
//		s1.isPass();
		s1.updateMarks(-11);
		System.out.println("---------------------------------------------------");
		s1.displayDetails();

	}

}
class StudentManagement{
	//data
	private String studentName;
	private int rollNumber;
	private double marks;
	// constructor
	StudentManagement(String studentName, int rollNumber, double marks){
		this.studentName = studentName;
		this.rollNumber = rollNumber;
		this.marks = marks;
	}
	//method
	void displayDetails() {
		System.out.println("Student Name :"+studentName);
		System.out.println("Student Roll Number :"+rollNumber);
		System.out.println("Student Marks :"+marks);
		isPass();
	}

	void updateMarks(double newMarks) {
		if(newMarks > 100 || newMarks < 0) {
			System.out.println("Invalid Marks");
		}else {
			marks = newMarks;
		}
		
	}

	void isPass() {
		if(marks>=33) {
			System.out.println("Passed");
		}else {
			System.out.println("Failed");
		}
	}
}
