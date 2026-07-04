package Basicmath;

public class perfectNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.print(checkPerfectNumber(6));

	}
	static boolean checkPerfectNumber(int num) {
		int sum = 1;
		for(int i=2;i*i<=num;i++) {
			if(num%i==0) {
				int firstFactor = i;
				int secondfactor = num/i;
				sum = sum + firstFactor+secondfactor;
			}
		}
		if(sum == num) {
			return true;
		}else {
			return false;
		}
	}

}
