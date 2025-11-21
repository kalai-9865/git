import java.util.Scanner;
public class Main2
{
	public static void main(String args[])
	{
		Scanner a=new Scanner(System.in);
		
		String name,brand,color,fuelType,plougingType,sunroof;
		int capacity,speed,noOfBlades,noOfEngines,maxAltitude,sizeOfWings,noOfGear;
		
		System.out.println("START THE GAME...!LOADING...!");
		System.out.println("");
		System.out.println("1.TRACTOR:");
		System.out.println("2:AEROPLANE");
		System.out.println("3.CAR:");
		System.out.print("ENTER YOUR OPTION:");
		int ch=a.nextInt();
		
		switch(ch)
		{
		case 1:
		
		System.out.println();
		System.out.print("ENTER VEHICLE NAME              :  ");
        name=a.next();
	
        System.out.print("ENTER TRACTOR BRAND             :  ");
        brand=a.next();

        System.out.print("ENTER TRACTOR COLOUR            :  ");
        color=a.next();
		
		System.out.print("ENTER TRACTOR FUEL TYPE         :  ");
        fuelType=a.next();

        System.out.print("ENTER TRACTOR CAPACITY          :  ");
        capacity=a.nextInt();
		
		System.out.print("ENTER TRACTOR SPEED             :  ");
        speed=a.nextInt();
		
		System.out.print("ENTER TRACTOR PLOUGING TYPE     :  ");
        plougingType=a.next();
		
		System.out.print("ENTER TRACTOR PLOUGING BLADES   :  ");
        noOfBlades=a.nextInt();
		
		Tractor t=new Tractor(name,brand,color,capacity,speed,fuelType,plougingType,noOfBlades);
		
		boolean find=true;
		do
		{
			
		System.out.println("");
		System.out.println("menu for tractor!.");
		System.out.println("");
		System.out.println("1.startEngine    : ");
		System.out.println("2.stopEngine     : ");
		System.out.println("3.accelerate     : ");
		System.out.println("4.brake          : ");
		System.out.println("5.ploughing      : ");
		System.out.println("6.ploughingBlade : ");
		System.out.println("7.speedUp        : ");
		System.out.println("8.speedDown      : ");
		System.out.println("9.displayInfo    : ");
		System.out.println("");
		
		System.out.print("ENTER YOUR CHOICE:");
		int option=a.nextInt();
		System.out.println("");
		
		if(option==1)
		{	
		    t.startEngine();
		}
		else if(option==2)
		{
	        t.stopEngine();
		}
		else if(option==3)
		{
		    t.accelerate();
		}
		else if(option==4)
		{
		    t.brake();
			find=false;
		}
		else if(option==5)
		{
		    t.ploughing();
		}
		else if(option==6)
		{
		    t.ploughingBlade();
		}
		else if(option==7)
		{
			System.out.println("tractor current speed  :  "+t.speedUp());
		}
		else if(option==8)
		{
			System.out.println("tractor current speed  :  "+t.speedDown());
		}	
		
		else if(option==9)
		{
		    t.displayInfo();
		}
		else
		{
			System.out.println("INVALID YOUR OPTION ! PLEASE ENTER THE CORRECT OPTION !.");
		}
		}
		while(find);
		break;	
		
		
		case 2:
		
		System.out.println();
		System.out.print("ENTER VEHICLE NAME                   :  ");
        name=a.next();
	
        System.out.print("ENTER AEROPLANES BRAND               :  ");
        brand=a.next();

        System.out.print("ENTER AEROPLANES COLOUR              :  ");
        color=a.next();
		
		System.out.print("ENTER AEROPLANES CAPACITY            :  ");
        capacity=a.nextInt();
		
		System.out.print("ENTER AEROPLANES MAX SPEED           :  ");
        speed=a.nextInt();
		
		System.out.print("ENTER AEROPLANES FUEL TYPE           :  ");
        fuelType=a.next();
		
		System.out.print("ENTER AEROPLANES NO.OF ENGINES       :  ");
        noOfEngines=a.nextInt();
	
		System.out.print("ENTER AEROPLANES MAX ALTITUDE        :  ");
        maxAltitude=a.nextInt();
		
		System.out.print("ENTER AEROPLANES MAX SIZE OF WINGS   :  ");
        sizeOfWings=a.nextInt();
		
		Aeroplane ap=new Aeroplane(name,brand,color,capacity,speed,fuelType,noOfEngines,maxAltitude,sizeOfWings);
		
		boolean proceed=true;
		do
		{
		System.out.println("");	
		System.out.println("menu for aeroplane!.");
		System.out.println("");
		System.out.println("1.startEngine  :");
		System.out.println("2.stopEngine   :");
		System.out.println("3.accelerate   :");
		System.out.println("4.brake        :");
		System.out.println("5.takeOff      :");
		System.out.println("6.landOf       :");
		System.out.println("7.wings        :");
		System.out.println("8..displayInfo :");
		System.out.println("9.altitude     :");
		
		System.out.println("");
		System.out.print("ENTER YOUR CHOICE:");
		int option=a.nextInt();
		System.out.println("");
		
		if(option==1)
		{
		ap.startEngine();
		}
		else if(option==2)
		{
		ap.stopEngine();
		}
		else if(option==3)
		{
		ap.accelerate();
		}
		else if(option==4)
		{
		ap.brake();
		proceed=false;
		}
		else if(option==5)
		{
		ap.takeOff();
		}
		else if(option==6)
		{
		ap.landOf();
		}
		else if(option==7)
		{
		ap.wings();
		}
		else if(option==8)
		{
        ap.displayInfo();
		}
		else if(option==9)
		{
		System.out.println("AEROPLANE CURRENT ALTITUDE  :  "+ap.altitude());
		}
		else
		{
			System.out.println("INVALID YOUR OPTION ! PLEASE ENTER THE CORRECT OPTION !.");
		}
		}
		while(proceed);
		break;
		
		case 3:

		System.out.println();
		System.out.print("ENTER VEHICLE NAME                :  ");
        name=a.next();
	
        System.out.print("ENTER CAR BRAND                   :  ");
        brand=a.next();

        System.out.print("ENTER CAR COLOUR                  :  ");
        color=a.next();
		
		System.out.print("ENTER CAR  CAPACITY               :  ");
        capacity=a.nextInt();
		
		System.out.print("ENTER CAR MAX SPEED               :  ");
        speed=a.nextInt();
		
		System.out.print("ENTER CAR  FUEL TYPE              :  ");
        fuelType=a.next();
		
		System.out.print("ENTER CAR SUN ROOF OPEN OR CLOSE  :  ");
		sunroof=a.next();
		
		System.out.print("ENTER NO CAR  GEARS               :  ");
		noOfGear=a.nextInt();
		
		Car1 c=new Car1 (name,brand,color,capacity,speed,fuelType,sunroof,noOfGear);
		
		boolean process=true;
		do
		{
		System.out.println("");	
		System.out.println("menu for car:");
		System.out.println("");
		System.out.println("1. startEngine  :");
		System.out.println("2. stopEngine   :");
		System.out.println("3. accelerate   :");
		System.out.println("4. brake        :");
		System.out.println("5. speedUp      :");
		System.out.println("6. speedDown    :");
		System.out.println("7. shiftUpGear  :");
		System.out.println("8. shiftDownGear:");
		System.out.println("9. startNitro   :");
		System.out.println("10. stopNitro   :");
		System.out.println("11. turnRight   :");
		System.out.println("12. trunLeft    :");
        System.out.println("13. sunRoof     :");		
		System.out.println("14. carInfo     :");
		System.out.println("");
		
		System.out.print("ENTER YOUR CHOICE:");
		int option=a.nextInt();
		System.out.println("");
		
        if(option==1)
		{
		c.startEngine();
		}
		else if(option==2)
		{
		c.stopEngine();
		}
		else if(option==3)
		{
		c.accelerate();
		}
		else if(option==4)
		{
		c.brake();
		process=false;
		}
		else if(option==5)
		{
		System.out.println("car current speed  : "+c.speedUp());
		}
		else if(option==6)
		{
		System.out.println("car current speed  : "+c.speedDown());
		}
		else if(option==7)
		{
		System.out.println("car current gear   : "+c.shiftUpGear());
		}
		else if(option==8)
		{
		System.out.println("car current gear   : "+c.shiftDownGear());
		}
		else if(option==9)
		{
		System.out.println("car current speed  : "+c.startNitro());
		}
		else if(option==10)
		{
		System.out.println("car current speed  : "+c.stopNitro());
		}
		else if(option==11)
		{
		c.turnRight();
		}
		else if(option==12)
		{
		c.trunLeft();
		}
		else if(option==13)
		{
		c.openSunroof();
		}
		else if(option==14)
		{
		c.displayInfo();
		}
		else 
		{
			System.out.println("INVALID YOUR OPTION ! PLEASE ENTER THE CORRECT OPTION !.");
		}
		}
		while(process);
		break;
		
		default:
			System.out.println("INVALID YOUR CHOICE!.");
     }
   }
}
  
