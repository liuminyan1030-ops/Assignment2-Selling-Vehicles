package problemdomain;

public class Hatchback extends Vehicle {

	private char hatchType;

	public Hatchback(long carID, String subtype, int speed, double fuel, int seats, int year, String drivetrain,int price, int quantity, char hatchType) {

		super(carID, "Hatchback", subtype, speed, fuel, seats, year, drivetrain, price, quantity);

		this.hatchType = hatchType;
	}

	public char getHatchType() {
		return hatchType;
	}

	@Override
	public String toString() {
		String hatchback;
		switch(hatchType) {
		case 'S':
			hatchback="Standard Liftgate";
			break;
		case 'T':
			hatchback="Split Liftgate";
			break;
		case 'P':
			hatchback="Power Liftgate";
			break;
		default:
			hatchback="";
		}
		return super.toString() + "\nHatchType :\t" + hatchback;
	}
	@Override
    public String fileFormat() {
        return getCarID()+";Hatchback;"+getSubtype()+";"+getSpeed()+";"+
               getFuel()+";"+getSeats()+";"+getYear()+";"+
               getDrivetrain()+";"+getPrice()+";"+getQuantity()+";"+hatchType;
    }
}
