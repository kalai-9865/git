public class Aeroplane extends Vehicle
{
   
    private int noOfEngines;
    private int maxAltitude;
	private int sizeOfWings;

    public Aeroplane(String name, String brand, String color, int capacity, int speed,
                       String fuelType, int noOfEngines, int maxAltitude,int sizeOfWings)
    {
        super(name, brand, color, capacity, speed, fuelType);
        this.noOfEngines=noOfEngines;
        this.maxAltitude=maxAltitude;
		this.sizeOfWings=sizeOfWings;
    }
	
	public int getnumEngine()
	{
		return noOfEngines;
	}
	public int getaltitude()
	{
		return maxAltitude;
	}
	public int getsizeWings()
	{
		return sizeOfWings;
	}

    int startAltitude=100;
	
    public int altitude()
	{
		
		startAltitude+=150;
		return startAltitude;
	}
   
    public void takeOff() 
	{
         System.out.println("AEROPLANE IS TAKE OFF SPEED RISING...");
    }
	
	public void landOf()
	{
		System.out.println("AEROPLANE IS LANDOF IN CORRECT TIME!");
	}
	
	public void wings()
	{
		  System.out.println("AEROPLANE WINGS IS LARGE SIZE...");
	}	

  
   public void displayInfo() 
	{
        super.displayInfo();
        System.out.println("NO.OF ENGINES  : " + noOfEngines);
        System.out.println("SIZE OF WINGS  : " + sizeOfWings);
		System.out.println("--------------------------------");
    }
	
}
