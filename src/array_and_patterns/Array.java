package array_and_patterns;
import java.util.*;
public class Array {
public static void main(String [] args) {
	
	    Scanner sc = new Scanner(System.in);
	    System.out.println("please enter your size");
		int size = sc.nextInt(); // take array size
		System.out.println("Array size is : "+size);
		int number [] = new int[size];
		// input
		for(int i=0 ; i < size; i++) {
			System.out.println("Please enter array element");
			number[i] = sc.nextInt();  // take input array element 
			System.out.println("Element of Array : "+number[i]);
			}
		System.out.println("What you want to search : ");
		int x = sc.nextInt();  // take input of search element
		System.out.println("Please search this value : "+x);
		for(int i = 0; i<number.length; i++) {
			if(number[i]==x) {
				System.out.println("your value found at index" +i);
			}
			else {
				System.out.println("This value is not in array !!!");
			}
		}
	}
	
	
	
}
