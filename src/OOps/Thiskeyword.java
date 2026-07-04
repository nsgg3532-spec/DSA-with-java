package OOps;

public class Thiskeyword {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		leptop l1 = new leptop("hp",59999,16);
		l1.display();
		

	}

}
class leptop{
	String brand;
	int price;
	int ram;
	leptop(String brand, int price, int ram){
		this.brand = brand;
		this.price = price;
		this.ram = ram;
		this.display();
	}
	void display() {
		System.out.println(brand);
		System.out.println(price);
		System.out.println(ram);
	}
	// a constructor can call different constructor
	void show() {
		this.display();
	}
	
}