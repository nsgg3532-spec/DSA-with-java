package OOps;

public class StudentRecordSystem {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Students newstd = new Students("Rahul",20,3.5);
		newstd.setAge(5);
		newstd.setGpa(5);;

	}

}
class Students {
    private String name;
    private int age;
    private double gpa;

    public Students(String name, int age, double gpa) {
        this.name = name;
        setAge(age); // Constructor mein bhi setter use karo taaki validation ho!
        setGpa(gpa);
    }

    // Setters with Validation
    public void setAge(int age) {
        if (age >= 0 && age <= 120) {
            this.age = age;
        } else {
            System.out.println("Invalid Age: " + age);
        }
    }

    public void setGpa(double gpa) {
        if (gpa >= 0.0 && gpa <= 4.0) {
            this.gpa = gpa;
        } else {
            System.out.println("Invalid GPA: " + gpa);
        }
    }

    // Getters: Data dekhne ke liye
    public void displayInfo() {
        System.out.println("Name: " + name + ", Age: " + age + ", GPA: " + gpa);
    }
}
