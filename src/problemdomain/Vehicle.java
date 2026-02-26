package problemdomain;

public abstract class Vehicle {

    private long carID;
    private String vehicleType;
    private String subtype;
    private int speed;
    private double fuel;
    private int seats;
    private int year;
    private String drivetrain;
    private int price;        
    private int quantity;

    public Vehicle(long carID, String vehicleType, String subtype,
                   int speed, double fuel, int seats, int year,
                   String drivetrain, int price, int quantity) {

        this.carID = carID;
        this.vehicleType = vehicleType;
        this.subtype = subtype;
        this.speed = speed;
        this.fuel = fuel;
        this.seats = seats;
        this.year = year;
        this.drivetrain = drivetrain;
        this.price = price;
        this.quantity = quantity;
    }

    // ====== Getters ======

    public long getCarID() { 
    	return carID;
    	}
    public String getVehicleType() {
    	return vehicleType; 
    	}
    public String getSubtype() { 
    	return subtype;
    	}
    public int getSpeed() { 
    	return speed; 
    	}
    public double getFuel() {
    	return fuel;
    	}
    public int getSeats() { 
    	return seats; 
    	}
    public int getYear() {
    	return year; 
    	}
    public String getDrivetrain() { 
    	return drivetrain;
    	}
    public int getPrice() { 
    	return price; 
    	}
    public int getQuantity() {
    	return quantity;
    	}
    
    public boolean isAvailable() {
    	return quantity>0;
    	

    	
    }
    public void checkout() {
    	if(isAvailable()) {
    		quantity--;
    	}
    	else {
    		System.out.println("Vehicle not available.");
    	}
    	
    }
    public abstract String fileFormat();

    @Override
    public String toString() {
        return "Car ID:\t\t" + carID +
               "\nVehicle Type:\t" + vehicleType +
               "\nSub Type:\t" + subtype +
               "\nSpeed:\t\t" + speed +
               "\nFuel:\t\t" + fuel +
               "\nNumber of Seats:\t" + seats +
               "\nYear:\t\t" + year +
               "\nDriveTrain:\t\t" + drivetrain +
               "\nPrice:\t\t" + price +
               "\nAvailable:\t\t" + quantity;
    }
}

