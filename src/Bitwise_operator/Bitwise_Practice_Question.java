package Bitwise_operator;

public class Bitwise_Practice_Question {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Q1 - Even or odd using bitwise operator
		int n= 10;
		if((n&1)==0) {
			System.out.println("Even");
		}else {
			System.out.println("Odd");
		}
		//Q2 - Power of two
		int m = 32;
		int count =0;
		// set bit count
		while(m!=0) {
		if((m&1)!=0) {
			// we found one setbit
			count++;
		}
		// right shit to remove this setbit
		m=m>>1;
		}
		System.out.println("Count of set bit is : "+count);
		// power of two
		int n1 = 20;
		if((n1&(n-1))==0) {
			System.out.println("Power of two");
		}else {
			System.out.println("Not power of 2");
		}
		//Q3 - Swapping 
		int a = 5;
		int b = 6;
		a = a ^ b;
		b = a ^ b;
		a = a ^ b;
		System.out.println(a);
		System.out.println(b);
		
		//Q4 - Find unique element
		int c = 1^2^1^2^3^3^4;
		System.out.println(c);
		
		//Q5 - Remove last set bit
		int d = 10;
		System.out.println(d&(n-1));
		
		//Q5 - Get last set bit (00001010)
		System.out.println(n&-(d));

	}

}
