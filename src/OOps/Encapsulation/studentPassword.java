package OOps.Encapsulation;

public class studentPassword {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student newStd = new Student("Rahul","singh");
		newStd.changePassword("rahul", "singh");
	}

}

class Student{
	String name;
	String password;
	
	public Student(String name, String password) {
		this.name = name;
		this.password = password;
	}
	// method
	public void changePassword(String oldpass, String newpass ) {
		if(this.password.equals(newpass)) {
			this.password = newpass;
			System.out.println("Password Change");
		} else {
			System.out.println("Wrong password");
		}
	}
}