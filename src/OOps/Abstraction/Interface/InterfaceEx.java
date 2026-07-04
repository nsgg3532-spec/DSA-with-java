package OOps.Abstraction.Interface;

public class InterfaceEx {

			public static void main(String[] args) {
				// TODO Auto-generated method stub
				Dolphin d1 = new Dolphin();
				d1.swim();
				d1.best();
				
				Hawels h1 = new Hawels();
				
				h1.swim();

			}

		}
		interface Fish{
			void swim();
		}
		class Hawels implements Fish{
			public void swim() {
				System.out.println("Hawels is Swiming");
			}
		}
		class Dolphin implements Fish{
			public void swim() {
				System.out.println("Dolphin is also swiming");
			}
			void best() {
				System.out.println("Dolphin is human friendly Fish");
			}
		}