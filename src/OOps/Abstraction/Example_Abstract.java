package OOps.Abstraction;

public class Example_Abstract {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Dolphin d1 = new Dolphin();
		d1.swim();
		d1.best();
		d1.eat();
		Hawels h1 = new Hawels();
		h1.eat();
		h1.swim();

	}

}
abstract class Fish{
	abstract void swim();
	void eat() {
		System.out.println("Fish eating");
	}
}
class Hawels extends Fish{
	void swim() {
		System.out.println("Hawels is Swiming");
	}
}
class Dolphin extends Fish{
	void swim() {
		System.out.println("Dolphin is also swiming");
	}
	void best() {
		System.out.println("Dolphin is human friendly Fish");
	}
}