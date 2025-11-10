# Fire Station Management System – Java OOP Project

This project is an object-oriented simulation of a fire station, built in Java using Eclipse.  
It models firefighters, fire trucks, and emergency calls, and simulates how the station allocates resources and responds to events.

## Main Features
- Management of firefighters and fire trucks  
- Queue of emergency calls with type and severity  
- Dispatching logic based on availability and requirements  
- Simulation loop showing team assignment and return  
- Clear OOP structure using classes, encapsulation, and modular design

## Project Structure
- **src/** – Java source files:
  - FireStation  
  - Firefighter  
  - FireTruck  
  - EmergencyCall  
  - Dispatcher  
  - Simulation / Main  
- **.project / .classpath** – Eclipse configuration files  
- (bin/ is excluded using `.gitignore`)

## How It Works
1. The station initializes its firefighters and trucks  
2. Emergency calls enter a queue  
3. The dispatcher assigns a team based on availability  
4. Teams handle the event and return after completion  
5. Simulation runs until all calls are resolved

## How to Run
1. Import the project into Eclipse  
2. Run the Main class  
3. Follow the simulation output in the console

## Purpose
Created as part of a university Object-Oriented Programming course.  
Demonstrates class design, OOP principles, and implementing a small simulation system in Java.
