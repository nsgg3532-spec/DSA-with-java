package OOps;


//public class Constructor {
//	public static void main(String [] args) {
//		StudentCons s1 = new StudentCons();
//		s1.display();
//	}
//
//}
//class StudentCons{
//	StudentCons(){
//		System.out.println("constructor called");
//	}
//}


// Default constructor=>


//class StudentCons{
//	// data 
//	String name;
//	int age;
//	// constructor
//	StudentCons(){
//		name ="Rahul Singh";
//		age = 20;
//	}
//	// method 
//	void display() {
//		System.out.println(name);
//		System.out.println(age);
//	}
//}

// Parameterized constructor

public class Constructor {
	public static void main(String [] args) {
		StudentCons s1 = new StudentCons("Rahul", 20);
		StudentCons s2 = new StudentCons("Amit", 22);
		StudentCons s3 = new StudentCons("Rohan", 18);
		s1.display();
		s2.display();
		s3.display();
	}

}

class StudentCons{
	// data 
	String name;
	int age;
	// constructor
	StudentCons(String n, int a){
		name =n;
		age = a;
	}
	// method 
	void display() {
		System.out.println(name);
		System.out.println(age);
	}
}