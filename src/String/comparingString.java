package String;

public class comparingString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// complare string using -> ==, .equals(), .equalsIgnoreCase();
		String name1 = "rahul";
		String name2 = "rahul";
		// 1.check variable refernce
		if(name1 == name2) {
			System.out.println("Same String");
		}else {
			System.out.println("Not same");
		}
		//2.actual content compare
		if(name1.equals(name2) ) {
			System.out.println("both are equal");
		}else {
			System.out.println("Both are not equal");
		}
		//3. match letter
		String name3 = "love";
		String name4 = "love";
		if(name3.equalsIgnoreCase(name4)){
			System.out.println("letter are same");
			
		}else {
			System.out.println("letter are not same");
		}
	}

}
