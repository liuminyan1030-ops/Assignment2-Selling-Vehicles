package problemdomain;

public class SUV extends Vehicle {

	public SUV(long carID, String subtype, int speed, double fuel, int seats, int year, String drivetrain, int price,
			int quantity) {

		super(carID, "SUV", subtype, speed, fuel, seats, year, drivetrain, price, quantity);
	}

	@Override
	public String fileFormat() {
		return getCarID() + ";SUV;" + getSubtype() + ";" + getSpeed() + ";" + getFuel() + ";" + getSeats() + ";"
				+ getYear() + ";" + getDrivetrain() + ";" + getPrice() + ";" + getQuantity();
	}

	@Override
	public String toString() {
		return super.toString()+ "\nDriveTrain:\t" +super.getDrivetrain();
	}
}
