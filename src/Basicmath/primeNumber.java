package Basicmath;

public class primeNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num = 10;
		System.out.print(isPrimeOrNot(num));

	}
	static boolean isPrimeOrNot(int num) {
//		for(int i = 2; i<=num-1;i++) { // it is take more time for exicution
		for(int i = 2; i*i<=num; i++) {
			if(num % i == 0) {
				return false;
			}
		}
		return true;
	}

}
