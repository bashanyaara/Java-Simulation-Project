import java.util.ArrayList;
import java.util.List;
public abstract class FireVehicle  implements  Comparable<FireVehicle>, ExperienceAble{
	int ID;  
	int waterAmount; 
	double eventCost;  
	double yearsExperience; 
	int numFighters;
	List <FireFighter> fighters;  
	FireCommander commander;
	

	public FireVehicle(int ID, int waterAmount, double eventCost, double yearsExperience) { //  בנאי אשר יוצר כלי רכב כללי לפי סט התכונות שלו
        this.ID = ID;
        this.waterAmount = waterAmount;
        this.eventCost = eventCost;
        this.yearsExperience = yearsExperience;
        this.fighters = new ArrayList<>();
        this.commander = null;
        
    }
	
	public void addFighter(FireFighter f) { // פונקצייה להוספת לוחם לכלי
		fighters.add(f);
    }
	
	public void addCommander(FireCommander f) { //פונקצייה להוספת מפקד לכלי 
        this.commander = f;
    }
	
	public int compareTo(FireVehicle other) { // שימוש בממשק comparabale 
	        return Integer.compare(this.waterAmount, other.waterAmount);
	}
	
	public double getYearsExperience() {
	       return this.yearsExperience;
	}
}


