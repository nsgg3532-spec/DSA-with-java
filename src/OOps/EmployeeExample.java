package OOps;

public class EmployeeExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee e1 = new Employee();
		e1.name="Amit";
		e1.salary =50000;
		e1.department= "IT";
		e1.display();

	}

}
class Employee{
	// data
	String name;
	int salary;
	String department;
	// method
	void display(){
		System.out.println("Name :"+name);
		System.out.println("Salary :"+salary);
		System.out.println("Department :"+department);
	}
}
