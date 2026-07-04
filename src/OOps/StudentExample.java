package OOps;

public class StudentExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		StudentEx s1 = new StudentEx();
		s1.age = 22;
		s1.course ="B.Tech";
		s1.name = "Rahul Singh";
		System.out.println(s1.name);
		System.out.println(s1.age);
		System.out.println(s1.course);
		s1.Study();
		s1.Sleep();
		s1.Play();

	}

}
class StudentEx {
	// data
	String name;
	int age;
	String course;
	// method
	void Study(){
		System.out.println("Student is study");
	}
	void Sleep() {
		System.out.println("Student is sleeping");
	}
	void Play() {
		System.out.println("Student is Playing");
	}
}