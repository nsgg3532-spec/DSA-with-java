package OOps;

public class Main {
    public static void main(String[] args) {
        // Yahan 'new' se Constructor call hua
        Student s1 = new Student("Rahul"); 
        
        // Yahan Method call hua
        s1.study(); 
        s1.fullname();
    }
}
class Student {
    String name;

    // Yeh hai CONSTRUCTOR (Object bante waqt chalta hai)
    public Student(String n) {
        name = n;
        System.out.println("Constructor chala: Student object ban gaya!");
//        study();
//        fullname();
    }

    // Yeh hai METHOD (Jab hum bulayenge tab chalega)
    public void study() {
        System.out.println(name + " padh raha hai.");
    }
    public void fullname(){
        String lastname = "singh";
        System.out.println("Full Name :"+name +" "+ lastname);
    }
}


