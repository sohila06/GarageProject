package garage;
//this class for whole parking lot
public class ParkingLot {
    private int capacity; // total number of spots
    private int occupied; // how mamy spots are taken

    public ParkingLot(int capacity){
        this.capacity = capacity; //set max spots
        this.occupied = 0;       //initial value
    }
    // try to park
    public boolean parkVehicle(Vehicle vehicle){
         if (occupied < capacity){ //check if there is space
            occupied++;
            System.out.println(vehicle.getPlatNumber() + " has been parked succesfully");
            return true;
        }
        else{
            System.out.println("Sorry no available spots");
            return false;
        }
    }
    // vehicle leave the parking lot
    public void leaveVehicle(Vehicle vehicle){
        if(occupied > 0 ){ // only if lot not empty
            occupied--;
            System.out.println(vehicle.getType() + " has left  the parking lot .");
        }
    }

    public int getSpotsAvalibale(){
        return capacity - occupied ; //return number of free spots
    }

        
        
}
