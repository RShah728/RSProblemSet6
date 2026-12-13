package edu.monmouth.problemset6;

import java.time.LocalDate;
import edu.monmouth.campusvehicle.*;

public class ProblemSet6 {

	public static void main(String[] args) {
		// declare reference to different types of CampusVehicles
		CampusVehicle golfCart1=null, golfCart2=null, golfCart3=null, maintenanceTruck1=null, 
				maintenanceTruck2=null, maintenanceTruck3=null, bicycle=null;
		// verify the Color values used here match yours
		// CampusVehicles instantiated here should succeed
		try {
			golfCart1 = new ElectricGolfCart(90, "muGolf Cart 1", "University Bluffs", true, Color.BLACK);		
			golfCart2 = new ElectricGolfCart(80, "muGolf Cart 2", "Library", true, Color.GREEN);
			golfCart3 = new ElectricGolfCart(85, "muGolf Cart 3", "Library", true, Color.GREEN);
			maintenanceTruck1 = new MaintenanceTruck(LocalDate.now(), "muTruck 1", "Laurel Hall", true, Color.WHITE);
			maintenanceTruck2 = new MaintenanceTruck(LocalDate.of(2026, 12, 7), "muTruck 2", "Laurel Hall", true, Color.WHITE);
			maintenanceTruck3 = new MaintenanceTruck(LocalDate.of(2026,  12, 7), "muTruck 3", "Laurel Hall", true, Color.WHITE);
			bicycle = new CampusVehicle("muVehicle 1", "University Bluffs", true, Color.GREEN);
			
			// print all Campus Vehicles instantiated above
			System.out.println("Printing All Campus Vehicles");
			System.out.println();
			
			System.out.println(golfCart1);
			System.out.println();
			
			System.out.println(golfCart2);
			System.out.println();

			System.out.println(golfCart3);
			System.out.println();

			System.out.println(maintenanceTruck1);
			System.out.println();

			System.out.println(maintenanceTruck2);
			System.out.println();

			System.out.println(maintenanceTruck3);
			System.out.println();

			System.out.println(bicycle);
			System.out.println();
			
			
			// attempt to check out each of the above (should all succeed)
			System.out.println("Checking out all vehicles.");
			golfCart1.checkOut();
			golfCart2.checkOut();
			golfCart3.checkOut();
			maintenanceTruck1.checkOut();
			maintenanceTruck2.checkOut();
			maintenanceTruck3.checkOut();
			bicycle.checkOut();

			System.out.println();
			
			
			
			// print return value of isAvailable (should all be false)
			System.out.println("Vehicle Availability After Check Out");
			System.out.println();
			
			
			System.out.println("Golf Cart 1 Availability: " + golfCart1.isAvailable());
			System.out.println();
			
			System.out.println("Golf Cart 2 Availability: " + golfCart2.isAvailable());
			System.out.println();

			System.out.println("Golf Cart 3 Availability: " + golfCart3.isAvailable());
			System.out.println();

			System.out.println("Maintenance Truck 1 Availability: " + maintenanceTruck1.isAvailable());
			System.out.println();

			System.out.println("Maintenance Truck 2 Availability: " + maintenanceTruck2.isAvailable());
			System.out.println();

			System.out.println("Maintenance Truck 3 Availability: " + maintenanceTruck3.isAvailable());
			System.out.println();

			System.out.println("Bicycle Availability: " + bicycle.isAvailable());
			
			
			System.out.println();
			
			
		} catch (CampusVehicleException e) {
			System.err.println("Cannot create a Campus Vehicle " + e.getMessage());
		}

		// for each of the above create a try / catch block
		// attempt to check out each (in its own try / catch)
		// each should generate an exception since they have been checked out
		
		System.out.println("Try and Catch check outs, They should all be an exception");
		System.out.println();
		
		try
		{
			golfCart1.checkOut();
		}
		catch (CampusVehicleException e)
		{
			System.err.println("Failed: " + e.getMessage());
		}
		
		try
		{
			golfCart2.checkOut();
		}
		catch (CampusVehicleException e)
		{
			System.err.println("Failed: " + e.getMessage());
		}
		
		try
		{
			golfCart3.checkOut();
		}
		catch (CampusVehicleException e)
		{
			System.err.println("Failed: " + e.getMessage());
		}
		
		try
		{
			maintenanceTruck1.checkOut();
		}
		catch (CampusVehicleException e)
		{
			System.err.println("Failed: " + e.getMessage());
		}
		
		try
		{
			maintenanceTruck2.checkOut();
		}
		catch (CampusVehicleException e)
		{
			System.err.println("Failed: " + e.getMessage());
		}
		
		try
		{
			maintenanceTruck3.checkOut();
		}
		catch (CampusVehicleException e)
		{
			System.err.println("Failed: " + e.getMessage());
		}
		
		try
		{
			bicycle.checkOut();
		}
		catch (CampusVehicleException e)
		{
			System.err.println("Failed: " + e.getMessage());
		}
		
		System.out.println();
		
		
		CampusVehicle failureUseCase=null;
		// verify exception is generated with invalid data
		try {
			failureUseCase = new CampusVehicle(null, "Campus Police", true, Color.GREEN);
		} catch (CampusVehicleException e) {
			System.err.println("Cannot instantiate " + e.getMessage());
		}
		try {
			failureUseCase = new CampusVehicle("", "Campus Police", true, Color.GREEN);
		} catch (CampusVehicleException e) {
			System.err.println("Cannot instantiate " + e.getMessage());
		}
		try {
			failureUseCase = new CampusVehicle("vehicle", null, true, Color.WHITE);
		} catch (CampusVehicleException e) {
			System.err.println("Cannot instantiate " + e.getMessage());
		}
		try {
			failureUseCase = new CampusVehicle("muVehicle", "", true, Color.WHITE);
		} catch (CampusVehicleException e) {
			System.err.println("Cannot instantiate " + e.getMessage());
		}
		try {
			 failureUseCase = new ElectricGolfCart(101, "muGolf Cart 1", "University Bluffs", true, Color.BLACK);
		} catch (CampusVehicleException e) {
			System.err.println("Cannot instantiate " + e.getMessage());
		}
		try {
			 failureUseCase = new ElectricGolfCart(-9, "muGolf Cart 1", "University Bluffs", true, Color.BLACK);
		} catch (CampusVehicleException e) {
			System.err.println("Cannot instantiate " + e.getMessage());
		}
		try {
			 failureUseCase = new ElectricGolfCart(90, "Golf Cart 1", "University Bluffs", true, Color.BLACK);	
		} catch (CampusVehicleException e) {
			System.err.println("Cannot instantiate " + e.getMessage());
		}
		try {
			 failureUseCase = new ElectricGolfCart(90, "", "University Bluffs", true, Color.BLACK);	
		} catch (CampusVehicleException e) {
			System.err.println("Cannot instantiate " + e.getMessage());
		}
		try {
			failureUseCase = new MaintenanceTruck(null, "muTruck", "Laurel Hall", true, Color.WHITE);
		} catch (CampusVehicleException e) {
			System.err.println("Cannot instantiate " + e.getMessage());
		}
		try {
			failureUseCase = new MaintenanceTruck(LocalDate.of(2027,  1, 1), "muTruck", "Laurel Hall", true, Color.WHITE);
		} catch (CampusVehicleException e) {
			System.err.println("Cannot instantiate " + e.getMessage());
		}



	}

}
