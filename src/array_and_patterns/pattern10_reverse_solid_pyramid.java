package array_and_patterns;

public class pattern10_reverse_solid_pyramid {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 4;
		// trangle
		for(int row =1; row<=n; row++) {
			for(int col =1; col<=n-row; col++) {
				System.out.print(" ");
			}
			for(int col =1; col<=2*row-1; col++) {
				System.out.print("*");
			}
			
			System.out.println();
		}
		// inverse trangle
		for(int row =1; row<=n; row++) {
			if(row==1) {
				continue;
			}
			for(int col =1; col<=row-1; col++) {
				System.out.print(" ");
			}
			for(int col =1; col<=2*n-2*row+1; col++) {
				System.out.print("*");
			}
			System.out.println();
		}
					

	}

}
