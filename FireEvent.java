import java.util.List;
import java.util.ArrayList;

public class FireEvent implements Comparable<FireEvent>{ // חתימה על ממשק comarabale 
	int level;
	String location;
	List<FireFighter> fightersInEvent;
	List<FireCommander> commandersInEvent; 
	List<FireVehicle> vehicleInEvent; 
	boolean active;
	int neededWater;
	
	
	public FireEvent(int level, String location) { // בנאי ליצירת אירוע אש 
		if (level < 1 || level > 10) {
            throw new RuntimeException("Level must be between 1 and 10."); // יצירת חריגה במידה ודרגת האירוע לא תקינה
        }
		this.level = level;
		this.location = location;
		this.fightersInEvent = new ArrayList<>();
        this.commandersInEvent = new ArrayList<>();
        this.vehicleInEvent = new ArrayList<>();
		this.active = true;
		this.neededWater = level*10000;
	}
	
	public int numOfFighters() { // פונקציה לחישוב מספר הלוחמים באירוע 
		return fightersInEvent.size(); // מחזיר את גודל הרשימה שמכילה את הלוחמים באירוע 
	}
	
	public int compareTo(FireEvent other) { // שימוש בממשק comparabale 
        return Integer.compare(this.level, other.level);
    }
	
}
