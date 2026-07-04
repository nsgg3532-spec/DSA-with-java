package Basicmath;

public class isPalindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		boolean ans = isPalindromes(12251);
		System.out.println(ans);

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
	static boolean isPalindromes(int num) {
		int originalNum = num;
		int reverseNum = reverseNum(num);
		if(originalNum == reverseNum) {
			System.out.println("it is palindrome");
			return true;
		} else {
			System.out.println("it is not palindronme");
			return false;
		}
	}

}
