package array_and_patterns;

public class array2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        // print highest number of an array
		int arr[] = {2,3,4,5,87,35,99,76};
		int max = arr[0];
		for(int i =0; i<arr.length; i++) {
			if(max < arr[i])
				max = arr[i];
		}
		System.out.println(max);
		
	}

}
