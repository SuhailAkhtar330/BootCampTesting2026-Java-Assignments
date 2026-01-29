package CaseStudy;

//Assignment 4
//Using constructor write a java program
//implement these methods
//--> car credentials
//--> Drive
//--> start
//--> seatBelt
//--> Accelerate
//--> speed
//--> break
//--> stop

class Car {
	
	public String CarBrand;
	public int speed;
	
	public Car(String brand, int speed) {
		this.CarBrand = brand;
		this.speed = setSpeed(speed);
	}
	
	public int setSpeed(int speed) {
		if(speed >= 0) {
			this.speed = speed;
		} else {
			this.speed = 0;
		}
		return speed;
	}
	
	public void start() {
		System.out.println("Start the car");
		SeatBelt();
	}
	
	public void SeatBelt() {
		System.out.println("Fasten the seat belt");
		Gear();
	}
	
	public void Gear() {
		System.out.println("Put the gear");
		Accelerate();
	}
	
	public void Accelerate() {
		System.out.println("Accelerate the car");
		Drive();
	}
	
	public void Drive() {
		System.out.println("Drive the Car");
		Break();
	}
	
	public void Break() {
		System.out.println("Push the break");
		Stop();
	}
	
	public void Stop() {
		System.out.println("Car Stopped!!");
	}
	
	void DisplayCarDetails() {
		System.out.println("Car Brand: "+CarBrand+" "+" car speed: "+speed);
	}
}

public class Assignment_04 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Car obj = new Car("Toyota", 120);
		
		obj.start();
		
		obj.DisplayCarDetails();

	}

}
