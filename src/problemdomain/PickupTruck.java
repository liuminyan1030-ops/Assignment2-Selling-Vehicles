package problemdomain;

public class PickupTruck extends Vehicle {

	private String cargoBeds;
	private int cargoCapacity;

	public PickupTruck(long carID, String subtype, int speed, double fuel, int seats, int year, String drivetrain,int price, int quantity, String cargoBeds, int cargoCapacity) {

		super(carID, "Pickup Truck", subtype, speed, fuel, seats, year, drivetrain, price, quantity);

		this.cargoBeds = cargoBeds;
		this.cargoCapacity = cargoCapacity;
	}

	public String getCargoBeds() {
		return cargoBeds;
	}

	public int getCargoCapacity() {
		return cargoCapacity;
	}

	@Override
	public String toString() {
		String cargoBedsText;
		switch(cargoBeds) {
		case "SB":
			cargoBedsText="Short Bed";
			break;
		case "EB":
			cargoBedsText="Extended Bed";
			break;
		case "DB":
			cargoBedsText="Dump Bed";
			break;
		default:
			cargoBedsText="";
			break;
		}
		return super.toString()  + "\nCargoCapacity:\t" + cargoCapacity+ "\nCargoBeds：\t" + cargoBedsText;
	}
	@Override
    public String fileFormat() {
        return getCarID()+";Pickup Truck;"+getSubtype()+";"+getSpeed()+";"+
               getFuel()+";"+getSeats()+";"+getYear()+";"+
               getDrivetrain()+";"+getPrice()+";"+getQuantity()+";"+cargoBeds+";"+cargoCapacity;
    }
}
