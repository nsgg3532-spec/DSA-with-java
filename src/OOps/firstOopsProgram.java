package OOps;

public class firstOopsProgram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		car mycar = new car();
	    mycar.brand = "Mahindra Thar";
	    mycar.start();

	}

}

class car {
	String brand; // property
	void start() { // method
		System.out.println(" Car is start");
	}
}


