package garage;
//parent class for all vechiles
public class Vehicle {
    private String plateNumber; // vehicle plate number
    private String type;        // vehicle type(car,bicycle,motorcycle)
    //constructor to set plate and type vehicle
    public Vehicle(String plateNumber,String type){
        this.plateNumber = plateNumber;
        this.type = type;
    }
    // two function geter to plate and type
    public String getPlatNumber(){
        return plateNumber;
    }

    public String getType(){
        return type;
    }

    // void function to display information
    public void vehicleInfo(){
        System.out.println("Enter your Plate Number : " + plateNumber);
        System.out.println("Enter your Vhicle Type : " + type);
    }
    
}

