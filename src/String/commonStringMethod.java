package String;

public class commonStringMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String name = " rahul singh";
		String about = "bliniar";
		System.out.println("Length of name :"+name.length());
		System.out.println("5 index of letter :"+name.charAt(5));
		System.out.println("Substring of name :"+name.substring(7,10));
		System.out.println("name contains in about or not :"+name.contains(about));
		System.out.println("name conver into upercase :"+name.toUpperCase());
		System.out.println("trim the name :"+name.trim());
		System.out.println("split about string :"+about.split(" "));
		System.out.println("value of :"+name.valueOf(false));
		

	}

}
