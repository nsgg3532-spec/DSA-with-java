package OOps.Inheritance;

public class E_Commerce_Discount_System {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Product[] myCart = {
	            new Electronics("Laptop", 50000), 
	            new Clothing("Shirt", 1000)
	        };
		for (Product p : myCart) {
            System.out.println("Final Price: " + p.getDiscountedPrice());
        }

	}

}
class Product{
	String name ;
	double price;
	public Product(String name, double price) {
		this.name = name;
		this.price = price;
	}
	double getDiscountedPrice() {
		return price;
	}
}
class Electronics extends Product{
	Electronics(String name,double price) {
		super(name, price);
	}
	double getDiscountedPrice() {
		return price * 0.8;
	}
}
class Clothing extends Product{
	public Clothing(String name, double price) {
		super(name, price);
	}
	double getDiscountedPrice() {
		return price * 0.5;
	}
}