import java.util.ArrayList;
import java.util.List;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Collections;


public class FatmaUnit {
	List<FireEvent> events; 
	String fightersFile; 
	String vehiclesFile; 
	List<FireFighter> availableFighters;
	List<FireCommander> availableCommanders; 
	List<FireTruck> availableTrucks; 
	List<FirePlane> availablePlanes; 

	
	public FatmaUnit(String FireFighter, String vehicle) {
		this.availableFighters = new ArrayList<>();
	    this.availableCommanders = new ArrayList<>();
	    this.availableTrucks = new ArrayList<>();
	    this.availablePlanes = new ArrayList<>();
	    this.events = new ArrayList<>();
        loadFighters(FireFighter);
        loadVehicles(vehicle);
	}


	private void loadVehicles(String vehicle) { // פונקציה לשיבוץ כלים ברשימת הכלים הזמינים מתוך הקובץ 
		try (BufferedReader inFile = new BufferedReader(new FileReader(vehicle))) {
	        String line = inFile.readLine(); // דילוג על כותרת
	        while ((line = inFile.readLine()) != null) {
	            String[] parts = line.split("\t");
	            if (parts.length >= 6) {
	                String type = parts[0];
	                int id = Integer.parseInt(parts[1]);
	                int waterAmount = Integer.parseInt(parts[2]);
	                double eventCost = Double.parseDouble(parts[3]);
	                double experience = Double.parseDouble(parts[4]);
	                int numFighters = Integer.parseInt(parts[5]); 

	                if (type.equalsIgnoreCase("T")) { //משאית
	                    FireTruck truck = new FireTruck(id, waterAmount, eventCost, experience, numFighters);
	                    addTruck (truck);
	                } else if (type.equalsIgnoreCase("P")) { //מטוס
	                    FirePlane plane = new FirePlane(id, waterAmount, eventCost, experience, numFighters);
	                    addPlane(plane);
	                }
	            }
	        }
	    } catch (IOException e) {
	        System.out.println("Error reading vehicles file: " + e.getMessage());
	    }
		
	}


	private void loadFighters(String FireFighter) { 
		try (BufferedReader inFile = new BufferedReader(new FileReader(FireFighter))) {
	        String line = inFile.readLine(); // דילוג על כותרת
	        while ((line = inFile.readLine()) != null) {
	        	try {
	        		String[] parts = line.split("\t");
	        		if (parts.length >= 4) {
	        			String name = parts[0];
	        			int id = Integer.parseInt(parts[1]);
	        			int age = Integer.parseInt(parts[2]);
	        			double experience = Double.parseDouble(parts[3]);
	        			if (parts.length == 5 && !parts[4].isEmpty()) {
	        					// מפקד
	        				int commandLevel = Integer.parseInt(parts[4]);
	                    	FireCommander commander = new FireCommander(name, id, age, experience, commandLevel);
	                    	addCommander(commander);
	        			} 
	        			else {
	        				// לוחם
	        				FireFighter fighter = new FireFighter(name, id, age, experience);
	        				addFighter(fighter);
	        			}
	        		}
	            }
	        	catch (RuntimeException e) {
                    System.out.println("Not suitable for commander");
                    continue;
	        	}
	        }
	    } catch (IOException e) {
	        System.out.println("Error reading fighters file: " + e.getMessage());
	    }
	}
	
	
	public boolean addCommander (FireCommander c) { // פונקציה להוספת מפקד פנוי 
		 if (!availableCommanders.contains(c)) {
			 availableCommanders.add(c);
			 return true;
		 }
		 return false;
	}
	
	public boolean addFighter (FireFighter f) { // פונקציה להוספת לוחם במידה והוא פנוי 
		 if (!availableFighters.contains(f)) {
			 availableFighters.add(f);
			 return true;
		 }
		 return false;
	}
	
	
	
	public boolean addTruck (FireTruck t) { // 
		 if (!availableTrucks.contains(t)) {
			 availableTrucks.add(t);
			 return true;
		 }
		 return false;
	}
	
	public boolean addPlane (FirePlane p) {
		 if (!availablePlanes.contains(p)) {
			 availablePlanes.add(p);
			 return true;
		 }
		 return false;
	}
	
	
	
	public boolean eventHandling (int level, String location) {
		FireEvent event = new FireEvent(level, location);
		events.add(event);
		int neededWater = 10000*level;
		if (level <= 5) {
			while (neededWater > 0) {
				if (!addtrucktoevent(event)) {
					return false;
				}
			}
			return true;
		}
		else if (level >5) {
			if (!addplanetoevent(event)) {
				return false;
			}
			if (!addplanetoevent(event)) {
				return false;
			}
			while (neededWater > 0) {
				if (!addtrucktoevent(event)) {
					return false;
				}
			}
		}
		return true;
	}
		
	
	private boolean addtrucktoevent(FireEvent event) {
		if (availableTrucks.size() == 0) {
			return false;
		}
		Collections.sort(availableTrucks);
		FireTruck currentTruck = availableTrucks.get(availableTrucks.size()-1);
		event.neededWater -= currentTruck.waterAmount;
		availableTrucks.remove(availableTrucks.size()-1);
		if (availableFighters.size() == 0) {
			System.out.println("No available truck");
			return false;
		}
		if (!addfighterstoevent(event, currentTruck)) {
			return false;
		}
		event.vehicleInEvent.add(currentTruck);
		return true;
	}
		
		
	
	
	private boolean addfighterstoevent(FireEvent event, FireVehicle v) {
		while (v.fighters.size() < v.numFighters) {
			if (availableFighters.size() == 0) {
				System.out.println("No available fighters");
				return false;
			}
			Collections.sort(availableFighters);
			FireFighter currentFighter = availableFighters.get(availableFighters.size()-1);
			availableFighters.remove(availableFighters.size()-1);
			v.addFighter(currentFighter);
			event.fightersInEvent.add(currentFighter);
		}
		if (availableCommanders.size() == 0) {
			System.out.println("No available commander");

			return false;
		}
		Collections.sort(availableCommanders);
		FireCommander currentCommander = availableCommanders.get(availableCommanders.size()-1);
		availableCommanders.remove(availableCommanders.size()-1);
		v.addCommander(currentCommander);
		event.commandersInEvent.add(currentCommander);
		return true;
	}


	private boolean addplanetoevent(FireEvent event) {
		if (availablePlanes.size() == 0) {
			return false;
		}
		Collections.sort(availablePlanes);
		FirePlane currentPlane = availablePlanes.get(availablePlanes.size()-1);
		event.neededWater -= currentPlane.waterAmount;
		availablePlanes.remove(availablePlanes.size()-1);
		if (!addfighterstoevent(event, currentPlane)) {
			return false;
		}
		return true;
		
	}


	
	public boolean closeEvent(String location) {
		for (int i = 0; i < events.size(); i++) {
		    FireEvent e = events.get(i);
		    if (e.location.equals(location)) {
		    		double avgFighterExperience = averageExperience(e.fightersInEvent);
		    		double avgVehicleExperience = averageExperience(e.vehicleInEvent);
		    		double totalCost = 0;
		    		totalCost += totalExpenses(e.fightersInEvent);
		    		totalCost += totalExpenses(e.commandersInEvent);
		    		totalCost += totalExpenses(e.vehicleInEvent);
		    		System.out.println("Fire event ended!");
		    		System.out.println("Location: '" + e.location + "'");
		    		System.out.println("Level: '" + e.level + "'");
		    		System.out.println("Number of fighters in the event: '" + e.numOfFighters() + "'");
		    		System.out.println("Fire fighters average years of experience: '" + avgFighterExperience + "'");
		    		System.out.println("Fire vehicles average years of experience: '" + avgVehicleExperience + "'");
		    		System.out.println("Event cost: '" + totalCost + "'");
		    }
	    	events.remove(e); 
	    	return true;
		}
		System.out.println("event not found!");
		return false; 
	}
	    			 
	
	public static double totalExpenses (List<? extends Comparable> list) {
		double totalCost = 0;
		if (list.size() == 0) {
			return 0;
		}
		if (list.get(0) instanceof FireVehicle) {
			for (int i = 0; i < list.size(); i++) {
				totalCost = totalCost + ((FireVehicle)list.get(i)).eventCost;
			}
		}
		if (list.get(0) instanceof FireFighter) {
			if (list.get(0) instanceof FireCommander) {
				for (int i = 0; i < list.size(); i++) {
					totalCost = totalCost + 300;
				}
			}
			for (int i = 0; i < list.size(); i++) {
				totalCost = totalCost + 200;
			}	
		}
		return totalCost;
	}
	
	
	public static double averageExperience(List<? extends ExperienceAble> list) {
		if (list.size() == 0) {
			return 0;
		}
		double totalExperience = 0;
		for (int i = 0; i < list.size(); i++) {
			totalExperience += ((ExperienceAble)list.get(i)).getYearsExperience();
		}
		int listSize = list.size();
		return (totalExperience / listSize);
	}
	
	
	
	public double averageAge(List<FireFighter> list) {
		  double totalAge = 0;
		  int count = 0;
		  for (int i = 0; i < list.size(); i++) {
			  FireFighter fighter = list.get(i);  
			  totalAge+= fighter.age;
			  count ++;
		  }
		  return totalAge/count;	 
	}
	
	
	
	public static Comparable getMax (List<? extends Comparable> list) { // פונקציה אשר מקבלת רשימה של אובייקטים ומחזירה את האובייקט עם המאפיין הרלוונטי המקסימלי
		Comparable Max = list.get(0); 
		for (int i = 1; i < list.size(); i++) { 
			Comparable currentItem = list.get(i); 
		    if (currentItem.compareTo(Max) > 0) { // שימוש בממשק comparabale 
		        Max = currentItem; 
		    }
		}
		    return Max;
	}
	
	
	
}
	


