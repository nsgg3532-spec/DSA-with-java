package OOps.Polymorphism;

public class Payment_Upcasting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		payment p;
		p = new upi();
		p.pay();
		p = new creditcard();
		p.pay();

	}

}
class payment {
	void pay() {
		
	}
}
class upi extends payment{
	void pay() {
		System.out.println("Pay by UPI");
	}
}
class creditcard extends payment{
	void pay() {
		System.out.println("Pay with CreditCard");
	}
}
