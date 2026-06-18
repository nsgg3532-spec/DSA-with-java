package array_and_patterns;

public class Pattern9_holo_rightangle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n =5;
		for(int row =1; row<=n; row++) {
			for(int col=1; col<=n-row; col++) {
				System.out.print(" ");
			}
		 	if(row == 1 || row ==n) {
		 		for( int col=1; col<= 2*row-1; col++) {
			 System.out.print("*");
		 		}
			} else {
				System.out.print("*");
				for(int col=1; col<=2*row-3; col++) {
					System.out.print(" ");
				}
				System.out.print("*");
			}
				
			System.out.println();
		}

	}

}
