package Bitwise_operator;

public class Operators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a = 5;
		int b = 6;
		//AND
		System.out.println(a&b);
		//OR
		System.out.println(a|b);
		//XOR
		System.out.println(a^b);
		//NOT
		System.out.println(~a);
		// left shift
		int num = 4;
		for(int i =1; i<=num; i++) {
			System.out.println(num<<i);
		}
		// Right shift
		int num1 = 100;
		for(int i = 1; i<=num1; i++) {
			System.out.println();
			System.out.print(num1>>i);
		}

	}

}
