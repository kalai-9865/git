import java.util.Scanner;
public class Car1 extends Vehicle
{
	private int noOfGears;
	private String  sunroof;

    public Car1(String name,String brand,String color,int capacity,int speed,String fuelType,String sunroof,int noOfGears)
	{
	super(name,brand,color,capacity,speed,fuelType);
	this.sunroof=sunroof;
	this.noOfGears=noOfGears;
    }
	
	public boolean getsunRoofCar()
	{
		System.out.println("SUN ROOF IS OPEN !...");
		return true;
	}
	
	public int getgearsCar()
	{
		return noOfGears;
	}
	
	public boolean openSunroof()
	{
		System.out.println("CAR SPECIFIC IN SUNROOF!");
		return true;
	}
	int startGear=1;
	public int shiftUpGear()
	{
		if(startGear<noOfGears)
		{
			startGear+=1;
		}
		System.out.print("CAR SHIFT UP GEAR LEVEL!");
		return startGear;	
	}

	public int shiftDownGear()
	{
        startGear-=1;
		System.out.print("CAR SHIFT DOWN GEAR LEVEL!");
		return startGear;
	}
	
	
	public int startNitro()
	{
	        if(onEngine)
			{
	        startSpeed+=50;
			System.out.print("START NITRO : ");
			}
			
			else 
	        {
		     System.out.println("ENGINE OF CURRENT SPEED!");
	        }
		   return startSpeed;      
	}
	
	public int stopNitro()
	{
		if(onEngine)
		{
		System.out.print("STOP NITRO : ");
		startSpeed-=50;
		}
		else
		{
			System.out.println("ENGINE OF SO NITRO OF.."+startSpeed);
		}
		return startSpeed;
		
	}
	public void displayInfo() 
	{
        super.displayInfo();
		System.out.println("--------------------------------");
    }
		
}
