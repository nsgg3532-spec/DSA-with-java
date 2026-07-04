package Basicmath;

public class reverseOfNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num = 1234582;
		int revNum = reverseNum(num);
		System.out.print(revNum );

	}
	static int reverseNum(int num) {
		int revNum = 0;
		//ans =ans*10+currentdigit
		while(num != 0) {
			int digit = num %10;
			revNum = revNum*10+digit;  
			num = num/10;
		}
		return revNum;
	}

}
