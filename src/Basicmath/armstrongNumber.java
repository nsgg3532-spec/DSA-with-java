package Basicmath;

public class armstrongNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.print(isarmstrongNumber(153));

	}
	static boolean isarmstrongNumber(int num) {
		int sum = 0;
		int originalNum = num;
		while(num != 0) {
			int digit = num %10;
			int cubeOfDigit = digit*digit*digit;
			sum = sum + cubeOfDigit;
			// digit remove from num
			num = num / 10;
			
		}
		if(sum ==originalNum) {
			return true;
		}else {
			return false;
		}
	}

}
