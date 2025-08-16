package garage;
// this class for parking spot
public class ParkingSpot {
    private int spotNumber;     // spot ID   
    private boolean isOccupied; // if spot taken = true  
    private Vehicle vehicle;    // vehicle in this spot
    //contructor to set spot number 
    public ParkingSpot(int spotNumber) {  
                                    
        this.spotNumber = spotNumber;
        this.isOccupied = false; // empty 
        this.vehicle = null;    // no vehicle 
    }
    //park a vehicle
    public boolean park(Vehicle vehicle) {
        if (!isOccupied) { 
            this.vehicle = vehicle;
            this.isOccupied = true;
            System.out.println("Vehicle " + vehicle.getType() + " parked at spot " + spotNumber + ".");
            return true;
        } else {
            System.out.println("Spot " + spotNumber + " is already occupied.");
            return false;
        }
    }
    // leave the spot
    public void leave() {
        if (isOccupied) {
            System.out.println("Vehicle " + vehicle.getType() + " left spot " + spotNumber + ".");
            this.vehicle = null;
            this.isOccupied = false;
        
        } 
    
    }
    
    //check if spot is taken
    public boolean isOccupied() {
        return isOccupied;
    }
    // get spot number
    public int getSpotNumber() {
        return spotNumber;
    }
    // get vehicle (type)
    public Vehicle getVehicle() {
        return vehicle;
    }
}
