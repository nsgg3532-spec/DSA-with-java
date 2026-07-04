package Collection_framework;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Arraylist_Practice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// strore 5 city name
//		List<String> city = new ArrayList<>();
//		city.add("Lucknow");
//		city.add("Gorakhpur");
//		city.add("delhi");
//		city.add("Ghaziabad");
//		System.out.println(city);
//		
//		// take 10 numbers and print there sum;
//		List<Integer> num = new ArrayList<>();
//		num.add(1);
//		num.add(1);
//		num.add(1);
//		num.add(1);
//		num.add(1);
//		num.add(1);
//		num.add(1);
//		num.add(1);
//		num.add(1);
//		num.add(1);
//		System.out.println(num);
//		int sum = 0;
//		for(int i : num) {
//			sum +=i;
//		}
//		System.out.println("Sum "+sum);
//		
//		//take 5 name of std and store in arraylist
//		List<String> studentname = new ArrayList<>();
//		Scanner sc = new Scanner(System.in);
//		
//		
//		for(int i=1; i<=5; i++) {
//			System.out.println("Enter Student Name :");
//			String name = sc.nextLine();
//			studentname.add(name);
//		}
//		
//		sc.close();
//		
//		System.out.println(studentname);
//		
		
		List<Integer> list = new ArrayList<>();
		list.add(10);
		list.add(20);
		list.add(30);
		list.add(40);
		list.add(50);
		System.out.println(list);
		list.add(2, 25);
		System.out.println(list);
		list.remove(Integer.valueOf(40));
		System.out.println(list);
		list.set(4, 100);
		System.out.println(list);
		System.out.println(list.indexOf(100));
		System.out.println(list.contains(30));
		

	}
	

}
