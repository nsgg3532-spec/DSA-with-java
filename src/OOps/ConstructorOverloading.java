package OOps;

public class ConstructorOverloading {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		books b1 = new books();
		books b2 = new books("Power of scycology");
		books b3 = new books("Think like a monk",300);
		b1.display();
		b2.display();
		b3.display();

	}

}
class books{
	// data 
	String name;
	int price;
	// constructor
	books(){
		name = "Rich Dad";
		price = 250;
	}
	books(String name){
		this.name = name;
	}
	books(String name, int price){
		this.name = name;
		this.price = price;
	}
	//method
	void display() {
		System.out.println("Book Name :"+name);
		System.out.println("Book Price :"+price);
	}
}