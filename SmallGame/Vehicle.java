interface Printable
{
	 
	 void startEngine();
	 void stopEngine() ;
	 void accelerate();
	 void brake();
	 int speedUp();
	 int speedDown();
	 void trunLeft();
	 void turnRight();
	 void displayInfo();
}

public class Vehicle implements Printable
{	
    private String name;
    private String brand;
    private String fuelType;
    private String color;
    private int capacity;
	private int speed;
    
	
    public Vehicle(String name,String brand,String color,int capacity,int speed,String fuelType)
	{
	this.name=name;	
    this.brand=brand;
    this.color=color;
    this.capacity=capacity;
	this.speed=speed;
    this.fuelType=fuelType;
    }
	public int getspeed()
	{
		return speed;
	}
	public String getName()
	{
		return name;
	}
	public String getBrand()
	{
		return brand;
	}
	public String getColor()
	{
		return color;
	}
	public int getCapacity()
	{
		return capacity;
	}

    public String getFueltype()
	{
	   return fuelType;	
	}
	
    
	boolean onEngine=false;
	
	public void startEngine()
	{
		System.out.println("ENGINE ON THE VEHICLE!");
		onEngine=true;
		
	}

	
    public void stopEngine() 
	{
		
	   System.out.println("ENGINE OF THE VEHICLE:") ;
	  
    }

    public void accelerate() 
	{
       System.out.println("ENGINE ON SO ACCELERATE ON SURE:") ;
	 
    }
	int startSpeed=10;
	
	public int speedUp()
	{
		startSpeed+=10;
		return startSpeed;
	}
	public int speedDown()
	{
		startSpeed-=10;
		return startSpeed;
	}
	
	public void turnRight()
	{
		System.out.println("TURN RIGHT:");
		
	}
	
  	public void trunLeft()
	{
		System.out.println("TURN LEFT:");
	}
	
    public void brake() 
	{
       System.out.println("BRAKE THE VEHICLE SO ATOMATICALY ENGINE ALSO OFF:") ;
	
    }

    public void displayInfo() 
	{
        System.out.println("---------- VEHICLE INFO -----------");
        System.out.println("Brand         : " +brand);
        System.out.println("Color         : " +color);
        System.out.println("Capacity      : " +capacity);
		System.out.println("maximum speed : " +speed);
        System.out.println("Fuel type     : " +fuelType);
		
	
    }
}