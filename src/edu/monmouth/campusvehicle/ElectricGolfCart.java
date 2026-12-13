package edu.monmouth.campusvehicle;

public class ElectricGolfCart extends CampusVehicle {

	private int batteryLevel;
	
	public ElectricGolfCart(int batteryLevel, String id, String location, boolean available, Color color) throws CampusVehicleException
	{
		super(id, location, available, color);
		setBatteryLevel(batteryLevel);
	}
	
	
	public int getBatteryLevel()
	{
		return batteryLevel;
	}
	
	public void setBatteryLevel(int batteryLevel) throws CampusVehicleException
	{
		
		if(batteryLevel < 0 || batteryLevel > 100)
		{
			throw new CampusVehicleException("Invalid Battery Level: " + batteryLevel + ". It has to be greater than or equal to 0 and less than or equal to 100.");
		}
		
		
		
		this.batteryLevel = batteryLevel;
	}
	
	
	@Override
	public String toString()
	{
		return super.toString() + "\nBattery Level: " + batteryLevel;
	}
	
	
	@Override
	public void checkOut() throws CampusVehicleException
	{
		
		
		if(super.isAvailable() == false)
		{
			throw new CampusVehicleException("Can't Check Out: Golf Cart is not available.");
		}
		
		
		if(batteryLevel <= 20)
		{
			throw new CampusVehicleException("Can't Check Out: Golf Cart does not have enough battery: " + batteryLevel + ". It must be over 20.");
		}
		
		
		super.checkOut();

		
	}
	
}
