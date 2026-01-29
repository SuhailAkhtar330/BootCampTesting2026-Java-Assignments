package CaseStudy;


//Assignment Use switch statement print current day and month.
public class Switch_St_Assignment_1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int inputForDay = 3;
		
		//Finding day name 
		String dayName;
		switch (inputForDay) {
            case 1: 
            	dayName = "Monday"; 
            	break;
            case 2: 
            	dayName = "Tuesday"; 
            	break;
            case 3: 
            	dayName = "Wednesday"; 
            	break;
            case 4: 
            	dayName = "Thursday"; 
            	break;
            case 5: 
            	dayName = "Friday"; 
            	break;
            case 6: 
            	dayName = "Saturday"; 
            	break;
            case 7: 
            	dayName = "Sunday";
            	break;
            default:
            	dayName = "Invalid day";

		}
		
		
		//Finding Month name
		
		int inputForMonth = 1;
		
		String monthName;
		
		switch (inputForMonth) {

            case 1: 
            	monthName = "January"; 
            	break;
            case 2: 
            	monthName = "February"; 
            	break;
            case 3: 
            	monthName = "March"; 
            	break;
            case 4: 
            	monthName = "April"; 
            	break;
            case 5: 
            	monthName = "May"; 
            	break;
            case 6: 
            	monthName = "June"; 
            	break;
            case 7: 
            	monthName = "July"; 
            	break;
            case 8: 
            	monthName = "August"; 
            	break;
            case 9: 
            	monthName = "September"; 
            	break;
            case 10: 
            	monthName = "October"; 
            	break;
            case 11: 
            	monthName = "November"; 
            	break;
            case 12: 
            	monthName = "December"; 
            	break;
            default:
            	monthName = "Invalid";

		}
		
		System.out.println("Day name is "+dayName + " Month name is "+ monthName );
		

	}

}
