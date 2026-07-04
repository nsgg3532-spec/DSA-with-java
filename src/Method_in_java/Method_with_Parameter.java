package Method_in_java;

public class Method_with_Parameter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		sum(5,10);// durning the fun call we can pass the value as parameter
		sum1(1,2);
		int result = add(272,28);
		System.out.println(result);

	}
	static void sum(int x, int y) {
		System.out.println("Sum = "+(x+y));
	}
	static void sum1(int y, int x) {
		System.out.println("Sum = "+(x+y));
	}
	//non-void returntype
	static int add(int p, int q) {
		int sum = p+q;
		return sum; // it help to return or store the value in new variable
	}
	

}
