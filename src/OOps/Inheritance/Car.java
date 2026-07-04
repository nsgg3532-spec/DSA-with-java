package OOps.Inheritance;

public class Car {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Thar myThar = new Thar();
		myThar.engine();
		System.out.println("Thar model:"+myThar.brand+" "+myThar.model);
		

	}

}
// parent class (base class)
class Vehicle{
	String brand = "mahindra";
	void engine() {
		System.out.println("two stock engine car");
	}
}
//child class(subclass)
class Thar extends Vehicle{
	String model = "thar4by4";
	// overriding 
	void engine() {
		System.out.println("four stock engine car");
	}
}