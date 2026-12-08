package enums;

public class enumDemo1 {
	public static void main(String[] args) {
		
		/*
		 * Enum --> Enumerations (Enumerated Types)
		 * Enum --> Predefined set of constants 
		 * Whenever We create a enum it override the java.lang.Enum -> [class]
		 */
		
	
		System.out.println(Day.SUNDAY);
		System.out.println(Day.SUNDAY.ordinal());// return the index of day
		System.out.println(Day.SUNDAY.name().toLowerCase());
		
		// OM BACKGROUND ENUM CONTAINS toString method 
		Day enumDay = Day.valueOf("MONDAY"); // RETURN TRUE IF ENUM DAY COANTAIN VALUE OTHER EXCEPTION 
		System.out.println(enumDay);
		
		// Array of Day
		
		System.out.println("---------------------------------------------");
		Day [] values = Day.values();
		
		for(Day e: values) {
			System.out.println(e);
		}
		System.out.println("---------------------------------------------");
		
		Day day1 = Day.MONDAY;

	}

}

 enum Day{
	 // final instances of day class
	 // Each Constants are by default static final and are Actylly [ Objects of Day Class ]
	 
	 
 SUNDAY,MONDAY,TUESDAY,WEDNESDAY,THURSDAY,FRIDAY,SATURDAY
}
 
 
 
	//Internal Working of Enum
	/**
	 * enum  Day {}
	 * it Convert Enum Day to 
	 * Compiler Create a Private constructor -> [ Whenever we create a private 
	 constructor of class we cannot create a object outside
	  
	 
	-------------------------------------------------------------------
	final class Day extends Enum<Day>{
	public static final Day SUNDAY = new Day();
	public static final Day MONDAY = new Day();
	public static final Day TUESDAY = new Day();
	public static final Day WEDNESDAY = new Day();
	public static final Day THURSDAY = new Day();
	public static final Day FRIDAY = new Day();
	public static final Day SATURDAY = new Day();
	
	private Day(){}
	
	}
    ------------------------------------------------------------------
    
       Day d1 = Day.SUNDAY
       Day d2 = Day.MONDAY
       Day d3 = Day.TUESDAY
       Day d4 = Day.WEDNESDAY
       Day d5 = Day.SUNDAY
   
    
                                               Day Object
    |-------|
    |SUNDAY | ----------------------> [      ] ( WEST object Reference )
    |       | d1 d5-----------------> 
    |-------|  
    |MONDAY | -----------------------> [      ] ( SOUTH object Reference )
    |       | d2 -------------------->
    | ------| 
    |TUESDAY| -----------------------> [      ] ( EAST object Reference )
    |       | d3 -------------------->
    |-------|
    |WEDNES | -----------------------> [      ] ( WEST object Reference )
    |  DAY  | d4 -------------------->
    |-------|                                        
                                                      
    ( Stack )                                     ( Heap )         
    
     if(d1 == d5) -> true
    
	 
	 */