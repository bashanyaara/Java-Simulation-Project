
public class FirePlane extends FireVehicle  {
	int minHeight;

	public FirePlane(int ID, int waterAmount, double eventCost, double yearsExperience, int minHeight) { // בנאי ליצירת מטוס כיבוי אש
		super(ID, waterAmount, eventCost, yearsExperience); 
		if (minHeight > 50) {
			throw new RuntimeException ("הגובה המינימלי לא יכול להיות גדול מ-50 מטרים.");
		}
		this.minHeight = minHeight; 
	}


}
