public class FireTruck extends FireVehicle{
	
	public FireTruck(int ID, int waterAmount, double eventCost, double yearsExperience, int numFighters) { // בנאי ליצירת משאית כיבוי אש
		super(ID, waterAmount, eventCost, yearsExperience);
		super.numFighters = numFighters;
		
	}
	

}
