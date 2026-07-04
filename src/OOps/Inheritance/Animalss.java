package OOps.Inheritance;

public class Animalss {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		dog d = new dog();
		d.Breath();
		d.Eat();d.Sleep();
		d.Sleep();
		d.bark();

	}

}
class Animalsss{
	// constructor
	Animalsss(){
		System.out.println("Animal constructor");
	}
	void Eat(){
		System.out.print("Eating....");
	}
	void Sleep() {
		System.out.println("Sleeping...");
	}
	void Breath() {
		System.out.println("Breathing...");
	}
}

class dog extends Animalsss{
	// constructor
	dog(){
		System.out.println("Dog constructor");
	}
	void bark() {
	System.out.println("Dog is Barking");
	}
	
}
class cat extends Animalsss{
	
}