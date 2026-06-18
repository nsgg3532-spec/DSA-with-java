package array_and_patterns;
import java.util.*;

public class Arrayques {
	public static void main(String[] args) {
//		we take a input as size of array and store in the array syntex of size 
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the size of array");
		int size = sc.nextInt();
		int marks[] = new int[size];
		// input
		for(int i=0;i<size; i++) {
			System.out.println("enter the element of array");
			marks[i] = sc.nextInt();
		}
		System.out.println("search this");
		int x =sc.nextInt();
		
		// output 
		for(int i=0; i<marks.length; i++) {
			if(marks[i]==x) {
				System.out.println(x+" is found on index  " +i);
			}
			else 
				System.out.println(x+" is not found");
			
		
		}
			
	
		
		
	}

}
