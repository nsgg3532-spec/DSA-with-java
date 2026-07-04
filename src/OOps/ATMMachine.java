package OOps;

public class ATMMachine {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BankAccount myAccount = new BankAccount("Rahul Singh",1000);
		myAccount.deposit(500);
		myAccount.withdraw(2000);
		System.out.println("Current Balance : "+	myAccount.getBalance());

	}

}
class BankAccount{
	String accountHolder ;
	private double balance;
	BankAccount(String accountHolder, double balance){
		this.accountHolder = accountHolder;
		this.balance = balance;
	}
	void deposit(double amount){
		if(amount>0) {
			balance +=amount;
			System.out.println("Deposit Succesfull : "+balance);
		}
	}
	void withdraw(double amount){
		if(amount<= balance) {
			balance -= amount;
			System.out.println("Withdraw Succesfull : "+balance);
		}else {
			System.out.println("Insufficient balance : "+balance);
		}
	}
	double getBalance(){
		return balance;
//		System.out.println("Current Balance - "+balance);
}
}
