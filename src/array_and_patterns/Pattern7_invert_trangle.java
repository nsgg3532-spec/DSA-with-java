package array_and_patterns;

public class Pattern7_invert_trangle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 4;
		for(int row =1; row<=n; row++) {
			for(int col = 1; col<=row-1; col++) {
				System.out.print(" ");
			}
			for(int col=1; col<=n-row+1; col++) {
				System.out.print("*");
			}
			for(int col =1; col<=n-row; col++) {
				System.out.print("*");
			}
			System.out.println();
			
		}

	}

}
