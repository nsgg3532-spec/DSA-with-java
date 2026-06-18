package array_and_patterns;

public class Pattern4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=5;
		for(int row =1; row<=n; row++) {
			for(int col = 1; col<=row;col++) {
				System.out.print("* ");
			}
			System.out.println();
		}

	}

}
