package OOps.ProjectsUsingOOps;

public class BankManagementSystem {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		bankAccount user1 = new bankAccount("Rahul",91002,200);
		user1.checkbalance();
		user1.deposit(100);
		user1.checkbalance();
		user1.withdraw(400);
		user1.checkbalance();
		

	}

}
class bankAccount{
	// data
	private String name;
	private int account;
	private double balance;
	// constructor
	bankAccount(String name, int account, double balance){
		this.name = name;
		this.account = account;
		this.balance = balance;
	}
	// methods
	void deposit(double amount) {
		if(amount >0) {
		balance += amount;
		System.out.println("Deposit "+amount+" Succesfull");
	}
}
	void withdraw(double amount) {
		if(amount <= balance) {
			balance -= amount;
			System.out.println("Withdraw "+amount+" Succesfull");
		} else {
			System.out.println("You can not Withdraw "+amount+" Beacuse");
			System.out.println("Infuciant Balance");
		}
	}
	void checkbalance() {
		System.out.println("Your balance is :"+balance);
	}
}