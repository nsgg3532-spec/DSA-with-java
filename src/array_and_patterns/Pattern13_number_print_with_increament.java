package array_and_patterns;

public class Pattern13_number_print_with_increament {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 5;
		int count = 1;
		for(int row =1; row<=n; row++) {
			for(int col =1; col<=row; col++) {
				System.out.print(count+" ");
				count++;
			}
			System.out.println();
		}

	}

}
