package OOps.Polymorphism;

public class ParentReference {

    public static void main(String[] args) {

        Animal a = new Dog();

        a.sound();

//        a.bark();

    }

}


	class Animal {

	    void sound() {
	        System.out.println("Animal");
	    }

	}

	class Dog extends Animal {

	    @Override
	    void sound() {
	        System.out.println("Dog");
	    }

	    void bark() {
	        System.out.println("Bark");
	    }

	}

