package String;

public class stringBasic {
	public static void main(String [] args) {
		// creation of string
		String str = "Love";
		//using new keyword
		String obj = new String("Lover");
		System.out.println(str);
		System.out.println(obj);
		String name = "rahul singh";
		//print the length of name
		System.out.println(name.length());
		//access the element
		System.out.println(name.charAt(0));
		// string is immutable
		String std = "ram";
//		String std = "laxman";
		System.out.println(std);
	}

}
