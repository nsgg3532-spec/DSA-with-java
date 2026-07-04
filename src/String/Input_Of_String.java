package String;

import java.util.Scanner;

public class Input_Of_String {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// sc-> next(), nextline()
		Scanner sc = new Scanner(System.in);
		// it print full one line sentence
		System.out.println("privide the string content  ");
		String str = sc.nextLine();
		System.out.println(str);
		// it print only first word
		System.out.println("provide string content  ");
		String str1 = sc.next();
		System.out.print(str1);

	}

}
