package array_and_patterns;

public class Pattern11_holo_reverse_pyramid {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n =4;
		for(int row =1; row<=n; row++) {
			for(int col=1; col<=n-row; col++) {
				System.out.print(" ");
			}
		 	if(row == 1) {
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
		// 2nd part
		for(int row=1; row<=n-1; row++) {
		
			for(int col=1; col<=row; col++) {
				System.out.print(" ");
			}
			if(row==(n-1)) {
				System.out.print("*");
			}else {
				System.out.print("*");
				 for(int col=1;col<=2*(n-row)-3;  col++) { // before it i was use col<= 2*n-2*row+1;
					 System.out.print(" ");
				 }
				 System.out.print("*");
			}
			
			 
			System.out.println();
		}

	}

}
