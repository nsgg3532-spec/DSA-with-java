package Basicmath;

public class lcmOfNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(getLCM(18,12));

	}
	static int getLCM(int a, int b) {
		int gcd = getGCD(a,b);
		int prod = a*b;
		int lcm = prod/gcd;
		return lcm;
	}
	static int getGCD(int a, int b) {
		//gcd(a,b) = gcd(b,a%b);
		while(b!=0) {
			int oldValueofb =b;
			b = a%b;
			a = oldValueofb;
		}
		int ans = a;
		return ans;
	}

}
