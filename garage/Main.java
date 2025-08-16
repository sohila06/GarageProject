package garage;

import java.util.Scanner;
// main program
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int capacity = 45; // total number of parking spots
        System.out.print(" parking lot capacity is : " + capacity);
        ParkingLot lot = new ParkingLot(capacity); // create parking lot with given capacity

        
        ParkingSpot[] spots = new ParkingSpot[capacity];  //array of parking spots
        for (int i = 0; i < capacity; i++) {
            spots[i] = new ParkingSpot(i + 1); // give spots numbers
        }

        boolean running = true; // to control while loop

        while (running) {  // main menu
            System.out.println("\n===== Parking System Menu =====");
            System.out.println("1. Park a Vehicle");
            System.out.println("2. Leave a Vehicle");
            System.out.println("3. Show Available Spots");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt(); // read user choise

            switch (choice) {
                case 1:
                    System.out.println("Choose vehicle type: 1-Car, 2-Bicycle, 3-Motorcycle");
                    int type = scanner.nextInt();
                    System.out.print("Enter plate number: ");
                    String plate = scanner.next();

                    Vehicle vehicle = null;
                    if (type == 1) vehicle = new Car(plate); 
                    else if (type == 2) vehicle = new Bicycle(plate);
                    else if (type == 3) vehicle = new Motorcycle(plate);

                    System.out.print("Choose parking spot (1 to " + capacity + "): ");
                    int spotNumber = scanner.nextInt();

                    if (spotNumber > 0 && spotNumber <= capacity) {
                        if (spots[spotNumber - 1].park(vehicle)) {
                            lot.parkVehicle(vehicle); // try to park

                            System.out.print("Enter payment amount: ");
                            double amount = scanner.nextDouble();
                            Payment payment = new Payment(amount);
                            payment.pay();
                        }
                    } else {
                        System.out.println("Invalid spot number.");
                    }
                    break;

                case 2:
                    System.out.print("Enter spot number to free: ");
                    int leaveSpot = scanner.nextInt();

                    if (leaveSpot > 0 && leaveSpot <= capacity) {
                        Vehicle leavingVehicle = spots[leaveSpot - 1].getVehicle();
                        spots[leaveSpot - 1].leave();
                        if (leavingVehicle != null) {
                            lot.leaveVehicle(leavingVehicle);  // free spote by plate
                        }
                    } else {
                        System.out.println("Invalid spot number.");
                    }
                    break;

                case 3:  // show only free spots
                    System.out.println("Available spots: " + lot.getSpotsAvalibale());
                    break;

                case 4:
                    running = false;
                    System.out.println("Exiting system..."); // stop loop and exit program
                    break;

                default: 
                    System.out.println("Invalid choice.");  //wrong input
                    break;
            }
        }

        scanner.close();
    }
}
