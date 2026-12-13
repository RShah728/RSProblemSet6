package edu.monmouth.campusvehicle;

public class CampusVehicle {
	private String id;
	private String location;
	private boolean available;
	private Color color;
	
	
	public CampusVehicle() throws CampusVehicleException 
	{

		this(CampusVehicleConstants.DEFAULT_ID, CampusVehicleConstants.DEFAULT_LOCATION, CampusVehicleConstants.DEFAULT_AVAILABLE);
		
	}
	
	
	public CampusVehicle(String id, String location, boolean available) throws CampusVehicleException 
	{
		this(id, location, available, CampusVehicleConstants.DEFAULT_COLOR);
	}
	
	
	public CampusVehicle(String id, String location, boolean available, Color color) throws CampusVehicleException
	{
		setId(id);
		setLocation(location);
		setAvailable(available);
		setColor(color);
	}
	
	
	public String getId() {
		return id;
	}
	
	
	
	public void setId(String id) throws CampusVehicleException 
	{
		
		if(id == null || id.length() == 0 || id.length() < CampusVehicleConstants.LOWER_LIMIT || id.length() > CampusVehicleConstants.UPPER_LIMIT || id.toUpperCase().startsWith(CampusVehicleConstants.ID_CHECK) == false)
		{
			
			throw new CampusVehicleException("Invalid ID: " + id + ". ID can't be null and the ID's character length must be between "
			+ CampusVehicleConstants.LOWER_LIMIT + " and " + CampusVehicleConstants.UPPER_LIMIT + " and it has to start with " + CampusVehicleConstants.ID_CHECK + ".");
			
		}
		else
		{
			this.id = id.toLowerCase();
		}
		
		
	}
	
	
	
	public String getLocation() {
		return location;
	}
	
	
	
	
	public void setLocation(String location) throws CampusVehicleException 
	{
		
		if(location == null || location.length() == 0)
		{
			
			throw new CampusVehicleException("Invalid Location: " + location + ". The location can't be null and it can't be empty and have no characters.");
			
		}
		else
		{
			String upperCaseLocation = location.toUpperCase();

			boolean foundLocation = false;
			
			for(int i = 0; i < CampusVehicleConstants.VALID_LOCATIONS.length; i++)
			{
				if(upperCaseLocation.equals(CampusVehicleConstants.VALID_LOCATIONS[i]))
				{
					this.location = location.toLowerCase();
					foundLocation = true;
					break;
				}
			}
			
			if(foundLocation == false)
			{

				throw new CampusVehicleException("Invalid Location: " + location + ". The location is not any of the valid locations.");

			}
			
			
		}
		
		
	}
	
	
	
	public boolean isAvailable() {
		return available;
	}
	
	
	public void setAvailable(boolean available) {
		this.available = available;
	}
	
	
	public void checkOut() throws CampusVehicleException {
		
		if(available == false)
		{
			throw new CampusVehicleException("Can't Check Out: The Vehicle is not available.");
		}
		
		available = false;

	}
	public void returnVehicle() {
		available = true;
	}
	
	
	public void setColor(Color color)
	{
		this.color = color;
	}
	
	public Color getColor()
	{
		return color;
	}
	
	
	@Override
	public String toString()
	{
		return "ID: " + id + "\nLocation: " + location + "\nAvailable: " + available + "\nColor: " + color;
	}
	

}
