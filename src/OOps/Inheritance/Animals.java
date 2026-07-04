package OOps.Inheritance;

public class Animals {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Dog myDog = new Dog();
		myDog.eat();

	}

}
class Animal{
	void eat() {
		System.out.println("animal eating");
	}
}
class Dog extends Animal{
	void eat() {
		System.out.println("Dog eating meat");
	}
}