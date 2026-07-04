package array_and_patterns;

public class Pattern14_leter_printing {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 5;
		for(int row = 1; row<=n; row++) {
			for(int col=1; col<=row; col++) {
				int a = col;
				int b = 'A'-1;
				int ans =a+b;
//				System.out.print(ans);
				char finalAns = (char)ans;
				System.out.print(finalAns+" ");
			}
			System.out.println();
		}

	}

}
