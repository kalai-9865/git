public class Tractor extends Vehicle 
{
    
	private String ploughingType;
	private int noOfBlades;
	
	
    public Tractor(String name,String brand,String color,int capacity,int speed,String fuelType,
	                   String ploughingType,int noOfBlades)
	{
	super(name,brand,color,capacity,speed,fuelType);
	this.ploughingType=ploughingType;
	this.noOfBlades=noOfBlades;
    }
	
	public String getTractorPlough()
	{
		return ploughingType;
	}
	
	public int getPloughingBlades()
	{
		return noOfBlades;
	}
	
	public void ploughing()
	{
		System.out.println("TRACTOR IS PLOUGING TYPE OF VEHICLE!");
	}
	
	public void ploughingBlade()
	{
		System.out.println("TRACTOR PLOUGING BLADES ARE PRESENT!");
	}
	
	
	public void displayInfo()
	{
		super.displayInfo();
		System.out.println("TRACTOR SPECIFIC PLOUGING TYPE   : "+ploughingType);
		System.out.println("TRACTOR SPECIFIC PLOUGING BLADES : "+noOfBlades);
		System.out.println("---------------------------------------");
	}
}
