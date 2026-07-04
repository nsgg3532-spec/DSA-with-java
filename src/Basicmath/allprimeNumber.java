package Basicmath;

public class allprimeNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 10;
		printAllPrimes(n);
		System.out.println(isPrimeOrNot(n));
	}
	static void printAllPrimes(int n) {
		for(int num = 2; num <= n; num++) {
			boolean isPrime = isPrimeOrNot(num);
			if(isPrime == true) {
				System.out.print(num);
			}
		}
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
