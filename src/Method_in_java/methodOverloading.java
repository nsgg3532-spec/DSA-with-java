package Method_in_java;

public class methodOverloading { // Method With Same Name -> Name same but signature always different  

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int result = add(1,2);
		System.out.println(result);
		int result2 = add(5,5,5);
		System.out.println(result2);

	}
    static int add(int p, int q) {
    	int ans1 = p+q;
    	return ans1;
    	
    }
    static int add(int a , int b , int c) {
    	int ans = a+b+c;
    	return ans;
    }

}
