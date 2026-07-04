package OOps.ProjectsUsingOOps;

public class VehicleManagementSystem {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Vehicle v;

		v = new Car(" Thar",200,"CNG");
		v.start();
		v.display();
		System.out.println();
		v = new Bike(" Hero",120,true);
		v.start();
		v.display();
// downcasting
		v = new Car(" Thar",200,"CNG");
		Car c = (Car) v;
		c.openSunroof();
	}

}
class Vehicle{
	//data 
	private String brand;
	private double speed;
	// constructor
	Vehicle(String brand, double speed ){
		this.brand = brand;
		this.speed = speed;
	}
	// method
	void start() {
		System.out.println("Vehicles is Starts");
	}
    void stop() {
    	System.out.println("Car Stop");
    }

	void display() {
		System.out.println("Vehicle Brand"+brand);
		System.out.println("Vehicle Speed"+speed);
	}
}
class Car extends Vehicle{
	private String fuelType;
	Car(String brand, double speed,String fuelType) {
		super(brand, speed);
		this.fuelType = fuelType;
	}
	
	@Override
	void start() {
		System.out.println("Car is Start");
	}
	void display() {
		super.display();
		System.out.println("Car Fuel type :"+fuelType);
	}
	void openSunroof() {
	    System.out.println("Sunroof Open");
	}
}
class Bike extends Vehicle{
	private boolean helmetRequired;
	Bike(String brand, double speed, boolean helmetRequired) {
		super(brand, speed);
		this.helmetRequired = helmetRequired;
	}@Override
	 void start() {
		System.out.println("Bike Started");
	}
	void display() {
		super.display();
		System.out.println("Helmate Required :"+helmetRequired);
	}
}
