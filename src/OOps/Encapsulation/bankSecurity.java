package OOps.Encapsulation;

public class bankSecurity {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		bankAccount  myAcc = new bankAccount();
		myAcc.deposit(500);
		System.out.println("Current Balance :"+myAcc.getbalance());

	}

}
class bankAccount{ // create class
	private double balance =1000; // initialize property
	public double getbalance() { // method
	 return balance;
	}
	public void deposit(double ammount) { // method
		if(ammount > 0) {
			balance += ammount;
			System.out.println("balance upadted");
		}
	}
}