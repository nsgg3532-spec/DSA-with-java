package Method_in_java;

public class callByValue {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num =5;
		System.out.println(num); // 1 print
		solve(num);
		System.out.println(num); // 4 print
	}
	static void solve(int num) {
		System.out.println(num); // 2 print 
		num = num*10;  // 3 print
		System.out.println(num); //3 print
	}

}
