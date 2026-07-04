package array_and_patterns;

public class Pattern12_number_printing {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n= 5;
		for(int row = 1; row <= n; row++) {
			for(int col = 1; col<=row; col++){
				System.out.print(col+" ");
				
			}
			System.out.println();
		}

	}

}
