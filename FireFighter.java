
public class FireFighter implements Comparable <FireFighter>, ExperienceAble{
	double yearsExperience;
	String name;
	int ID;
	int age;
	
	 public FireFighter(String name, int ID, int age, double yearsExperience) { // בנאי אשר יוצר לוחם בעל תכונות בסיסיות 
		this.name = name;
	    this.ID = ID;
	    this.age = age;
	    this.yearsExperience = yearsExperience;
	}
	
	public FireFighter(String name, int ID, int age) {
		this(name, ID, age, 0);
	}
	
	public int compareTo(FireFighter other) { // שימוש בממשק comparabale 
        return Double.compare(this.yearsExperience, other.yearsExperience);
    }
	
	 public double getYearsExperience() {
	        return this.yearsExperience;
	 }

}
