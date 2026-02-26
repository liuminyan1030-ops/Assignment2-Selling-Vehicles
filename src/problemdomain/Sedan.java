package problemdomain;

public class Sedan extends Vehicle {

    private char trunkSize;  

    public Sedan(long carID, String subtype, int speed, double fuel, int seats, int year, String drivetrain, int price, int quantity, char trunkSize) {

        super(carID, "Sedan", subtype, speed, fuel, seats, year, drivetrain, price, quantity);

        this.trunkSize = trunkSize;
    }

    public char getTrunkSize() {
        return trunkSize;
    }

    @Override
    public String toString() {

        String trunkModel;

        switch(trunkSize) {
            case 'L':
                trunkModel = "Large/spacious Trunk";
                break;
            case 'S':
                trunkModel = "Small Trunk";
                break;
            case 'M':
                trunkModel = "Moderate Trunk";
                break;
            default:
                trunkModel = "";
        }

        return super.toString() +
               "\nTrunk Size:\t" + trunkModel;
    }

    @Override
    public String fileFormat() {
        return getCarID()+";Sedan;"+getSubtype()+";"+getSpeed()+";"+
               getFuel()+";"+getSeats()+";"+getYear()+";"+
               getDrivetrain()+";"+getPrice()+";"+getQuantity()+";"+trunkSize;
    }
}

