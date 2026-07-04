package Method_in_java;

public class methodSyntax {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 solve();
		 print2Table(); // method call
		 solve();

	}// without parameter
	static void print2Table(){
		for(int i=1; i<=10;i++) {
			System.out.println(2*i);
		}
	}
	static void solve() {
		System.out.println("Hello guys");
		
	}

}
