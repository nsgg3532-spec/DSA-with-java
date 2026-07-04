package OOps.Inheritance;

public class SuperKeyword {
	public static void main(String[] args) {
     Doges d = new Doges();
     d.sound();
 }
}
class Animall {

 void sound() {
     System.out.println("Animal Sound");
 }

}

class Doges extends Animall {

 @Override
 void sound() {

      super.sound(); // yah parent ke method ko exicute karne me help kar raha hai

     System.out.println("Dog Bark");

 }

}