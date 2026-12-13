package edu.monmouth.campusvehicle;

import java.time.LocalDate;

public class MaintenanceTruck extends CampusVehicle {

	private LocalDate lastCheckUp;
	
	public MaintenanceTruck(LocalDate lastCheckUp, String id, String location, boolean available, Color color) throws CampusVehicleException
	{
		super(id, location, available, color);
		setLastCheckUp(lastCheckUp);
	}
	
	
	public LocalDate getLastCheckUp()
	{
		return lastCheckUp;
	}
	
	
	public void setLastCheckUp(LocalDate lastCheckUp) throws CampusVehicleException
	{
		
		if(lastCheckUp == null)
		{
			throw new CampusVehicleException("Invalid lastCheckUp, The value can't be null.");
		}
		
		if(lastCheckUp.isAfter(LocalDate.now()))
		{
			throw new CampusVehicleException("Invalid lastCheckUp, The value can't be set in the future.");
		}
		
		
		this.lastCheckUp = lastCheckUp;
	}
	
	
	@Override
	public String toString()
	{
		return super.toString() + "\nLast Check Up: " + lastCheckUp;

	}
	
	@Override
	public void checkOut() throws CampusVehicleException
	{

		
		if(super.isAvailable() == false)
		{
			throw new CampusVehicleException("Can't Check Out: The Maintenance Truck is not available.");
		}
		
		
		if(!lastCheckUp.isAfter(LocalDate.now().minusDays(10)))
		{
			throw new CampusVehicleException("Can't Check Out: The last check up was: " + lastCheckUp + ". It is not in the last 10 days.");
		}
		
		super.checkOut();

		
	}
	
}
