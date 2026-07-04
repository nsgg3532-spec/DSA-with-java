package OOps;

public class MobileSpecification {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Mobile m1 = new Mobile("Realme",15000, 8);
		Mobile m2 = new Mobile("Sumsung",15000, 16);
		Mobile m3 = new Mobile("Apple",15000, 8);
		m1.display();
		m2.display();
		m3.display();

	}

}
class Mobile{
	// data
	String brand;
	double price;
	int ram;
	// constructor
//	Mobile(String b, double p, int r){
//		brand = b;
//		price = p;
//		ram = r;
//	}
	Mobile(String brand, double price, int ram){
		this.brand = brand;
		this.price = price;
		this.ram = ram;
	}
	// method 
	void display() {
		System.out.println(brand);
		System.out.println(price);
		System.out.println(ram);
	}
}
