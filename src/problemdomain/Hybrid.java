package problemdomain;

public class Hybrid extends Vehicle {

	private String powerTrain;
	private int electricRange;

	public Hybrid(long carID, String subtype, int speed, double fuel, int seats, int year, String drivetrain, int price,int quantity, String powerTrain, int electricRange) {

		super(carID, "Hybrid", subtype, speed, fuel, seats, year, drivetrain, price, quantity);

		this.powerTrain = powerTrain;
		this.electricRange = electricRange;
	}

	public String getPowerTrain() {
		return powerTrain;
	}

	public int getElectricRange() {
		return electricRange;
	}

	@Override
	public String toString() {
		String powerTrainText;
		switch(powerTrain) {
		case "E":
			powerTrainText="Series Hybrid";
			break;
		case "A":
			powerTrainText="Parallel Hybrid";
			break;
		case "PHEV":
			powerTrainText="PHSeries HybridV";
			break;
		default:
			powerTrainText="";
		}
		return super.toString() + "\nPowerTrain:\t" + powerTrainText + "\nElectricRange:\t" + electricRange;
	}
	@Override
    public String fileFormat() {
        return getCarID()+";Hybrid;"+getSubtype()+";"+getSpeed()+";"+
               getFuel()+";"+getSeats()+";"+getYear()+";"+
               getDrivetrain()+";"+getPrice()+";"+getQuantity()+";"+powerTrain+";"+electricRange;
    }
}
