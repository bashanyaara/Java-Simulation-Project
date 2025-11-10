public class FireCommander extends FireFighter{
	int commandLevel;
	
	

		public FireCommander (String name, int ID, int age, double yearsExperience, int commandLevel) { // בנאי אשר יוצר מפקד בעל דרגת פיקוד בנוסף לתכונות הלוחם
			super (name, ID, age, yearsExperience);
			this.commandLevel = commandLevel;
			if (yearsExperience < 3) {
				throw new RuntimeException("FireCommander must have at least 3 years of experience.");
			}	
		}
	
	
	public int compareTo(FireCommander other) { // שימוש בממשק comparabale 
        return Integer.compare(this.commandLevel, other.commandLevel);
    }
}

