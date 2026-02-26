package manager;

import java.io.*;
import java.util.*;

import problemdomain.Hatchback;
import problemdomain.Hybrid;
import problemdomain.PickupTruck;
import problemdomain.SUV;
import problemdomain.Sedan;
import problemdomain.Vehicle;

public class VehicleManager {
	private ArrayList<Vehicle> vehicles = new ArrayList<>();
	private Scanner scanner = new Scanner(System.in);
	private final String FILE_PATH = "res/vehicles.txt";

	public VehicleManager() {
		loadVehicleList();
		displayMenu();
	}

	private void loadVehicleList() {
		File file = new File(FILE_PATH);
		try {
			Scanner in = new Scanner(file);
			while (in.hasNextLine()) {
				String line = in.nextLine();
				String[] tokens = line.split(";");
				long carID = Long.parseLong(tokens[0]);
				int firstDigit = Integer.parseInt(tokens[0].substring(0, 1));
				if (firstDigit == 1) {
					Sedan s = new Sedan(carID, tokens[2], Integer.parseInt(tokens[3]), Double.parseDouble(tokens[4]),
							Integer.parseInt(tokens[5]), Integer.parseInt(tokens[6]), tokens[7],
							Integer.parseInt(tokens[8]), Integer.parseInt(tokens[9]), tokens[10].charAt(0));
					vehicles.add(s);
				} else if (firstDigit == 2) {
					Hatchback h = new Hatchback(carID, tokens[2], Integer.parseInt(tokens[3]),
							Double.parseDouble(tokens[4]), Integer.parseInt(tokens[5]), Integer.parseInt(tokens[6]),
							tokens[7], Integer.parseInt(tokens[8]), Integer.parseInt(tokens[9]), tokens[10].charAt(0));
					vehicles.add(h);
				} else if (firstDigit == 3) {
					SUV suv = new SUV(carID, tokens[2], Integer.parseInt(tokens[3]), Double.parseDouble(tokens[4]),
							Integer.parseInt(tokens[5]), Integer.parseInt(tokens[6]), tokens[7],
							Integer.parseInt(tokens[8]), Integer.parseInt(tokens[9]));
					vehicles.add(suv);
				} else if (firstDigit == 4 || firstDigit == 5) {
					Hybrid hb = new Hybrid(carID, tokens[2], Integer.parseInt(tokens[3]), Double.parseDouble(tokens[4]),
							Integer.parseInt(tokens[5]), Integer.parseInt(tokens[6]), tokens[7],
							Integer.parseInt(tokens[8]), Integer.parseInt(tokens[9]), tokens[10],
							Integer.parseInt(tokens[11]));
					vehicles.add(hb);
				} else if (firstDigit == 6) {
					PickupTruck pt = new PickupTruck(carID, tokens[2], Integer.parseInt(tokens[3]),
							Double.parseDouble(tokens[4]), Integer.parseInt(tokens[5]), Integer.parseInt(tokens[6]),
							tokens[7], Integer.parseInt(tokens[8]), Integer.parseInt(tokens[9]), tokens[10],
							Integer.parseInt(tokens[11]));
					vehicles.add(pt);
				}
			}
			in.close();
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
	}

	private void displayMenu() {
		int option = 0;
		while (option != 5) {
			System.out.println("Welcome to DriverMasters");
			System.out.println("Please choose any option below");
			System.out.println("-----------------------------------------------------------------------");
			System.out.println("1            Purchase Vehicle");
			System.out.println("2            Display Vehicles by Type");
			System.out.println("3            Display Vehicles by Subtype");
			System.out.println("4            Produce a Random List of Vehicles");
			System.out.println("5            Save & Exit");
			System.out.print("\nEnter option: ");
			option = scanner.nextInt();
			scanner.nextLine();
			switch (option) {
			case 1:
				purchaseVehicle();
				break;
			case 2:
				displayVehiclesByType();
				break;
			case 3:
				displayVehiclesBySubtype();
				break;
			case 4:
				produceARandomListOfVehicles();
				break;
			case 5:
				saveVehicleListToFile();
				System.out.println("Saving Vehicles... Done!");
				System.out.println("\nGoodbye!");
				break;
			default:
				System.out.println("Invalid option!");
			}
		}
	}

	private void purchaseVehicle() {
		System.out.print("Enter CarId: ");
		long carID = scanner.nextLong();
		scanner.nextLine();
		boolean found = false;
		for (Vehicle v : vehicles) {
			if (v.getCarID() == carID) {
				found = true;
				if (v.isAvailable()) {
					v.checkout();
					System.out.println("\nThe Vehicle \"" + v.getVehicleType() + " " + v.getSubtype()
							+ "\"has been checked out.\n");
				} else {
					System.out.println("Vehicle not available.");
				}
				break;
			}
		}
		if (!found) {
			System.out.println("Car ID not found.");
		}
	}

	private void displayVehiclesByType() {
		System.out.print("Enter vehicle type to search for:(Sedan,SUV,Hatchback,Pickup Truck and Hybrid car)");
		String type = scanner.nextLine();
		boolean found = false;
		for (Vehicle v : vehicles) {
			if (v.getVehicleType().equalsIgnoreCase(type)) {
				if (!found) {
					System.out.println("Matching vehicles: ");
					found = true;
				}
				System.out.println(v.toString());
				System.out.println();

			}

		}
		if (!found) {
			System.out.println("No matching vehicles found.");
		}
	}

	private void displayVehiclesBySubtype() {

		System.out.println("#   Sub Type");
		System.out.println("1   Sedan");
		System.out.println("2   HatchBack");
		System.out.println("3   SUV");
		System.out.println("4   Hbrid");
		System.out.println("5   Pickup Truck");
		System.out.print("Enter type of vehicle: ");
		int type = scanner.nextInt();
		scanner.nextLine();

		switch (type) {
		case 1:
			System.out.print(
					"Enter a format (L for Large/Spacious trunk, S for Small Trunk, or M for Moderate Trunk):  ");
			char trunkSize = scanner.nextLine().toUpperCase().charAt(0);
			System.out.println();
			System.out.println("Matching vehicles: ");
			for (Vehicle v : vehicles) {
				if (v instanceof Sedan) {
					Sedan s = (Sedan) v;
					if (s.getTrunkSize() == trunkSize) {

						System.out.println(v.toString());
					}
				}

			}
			System.out.println();
			System.out.println();
			break;
		case 2:
			System.out
					.print("Enter HatchType (S for Standard Liftgate, T for Split Liftgate, P for Power Liftgate) : ");
			char hatchBack = scanner.nextLine().toUpperCase().charAt(0);
			System.out.println();
			System.out.println("Matching vehicles: ");
			for (Vehicle v : vehicles) {
				if (v instanceof Hatchback) {
					Hatchback h = (Hatchback) v;
					if (h.getHatchType() == hatchBack) {

						System.out.println(v.toString());
						System.out.println();
					}

				}
			}
			System.out.println();
			break;
		case 3:
			System.out.print("Enter Drivetrain (AWD for All Wheel Drive, 4WD for Four Wheel Drive):  ");
			String drivetrain = scanner.nextLine().toUpperCase();
			System.out.println();
			System.out.println("Matching vehicles: ");
			for (Vehicle v : vehicles) {
				if (v instanceof SUV) {
					SUV suv = (SUV) v;
					if (suv.getDrivetrain().equalsIgnoreCase(drivetrain)) {

						System.out.println(v.toString());
						System.out.println();
					}

				}
			}
			System.out.println();
			break;
		case 4:
			System.out.print(
					"Enter a PowerTrain (E for Series Hybrid , A for Parallel Hybrid, PHEV for Plug-in Hybrid):  ");
			String powerTrain = scanner.nextLine().toUpperCase();
			System.out.println();
			System.out.println("Matching vehicles: ");
			for (Vehicle v : vehicles) {
				if (v instanceof Hybrid) {
					Hybrid h = (Hybrid) v;
					if (h.getPowerTrain().equalsIgnoreCase(powerTrain)) {

						System.out.println(v.toString());
						System.out.println();
					}

				}
			}
			System.out.println();
			break;
		case 5:
			System.out.print("Enter CargoBeds (SB for Short Beds , EB for Extended Beds, DB for Dump Beds):  ");
			String cargoBeds = scanner.nextLine().toUpperCase();
			System.out.println();
			System.out.println("Matching vehicles: ");
			for (Vehicle v : vehicles) {
				if (v instanceof PickupTruck) {
					PickupTruck pt = (PickupTruck) v;
					if (pt.getCargoBeds().equalsIgnoreCase(cargoBeds)) {

						System.out.println(v.toString());
						System.out.println();
					}

				}
			}

			break;
		default:
			System.out.println("No match!");
			System.out.println();

		}
	}

	private void produceARandomListOfVehicles() {
		System.out.println("Enter number of vehicles to display: ");
		int number = scanner.nextInt();
		scanner.nextLine();
		while (number < 0 || number > vehicles.size()) {
			System.out.println("Invalid input, please try again!");
			number = scanner.nextInt();
			scanner.nextLine();
		}
		System.out.println("Random Vehicles:");
		ArrayList<Vehicle> vh = new ArrayList<>(vehicles);
		Collections.shuffle(vh);
		for (int i = 0; i < number; i++) {
			Vehicle vhc = vh.get(i);
			System.out.println(vhc.toString());
			System.out.println();
			System.out.println("------------------------------------------------");
		}
	}

	private void saveVehicleListToFile() {
		PrintWriter out;
		try {
			out = new PrintWriter(FILE_PATH);
			for (Vehicle v : vehicles) {
				out.println(v.fileFormat());
			}
			out.close();
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
	}

}
