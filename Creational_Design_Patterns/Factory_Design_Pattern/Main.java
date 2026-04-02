// cd "/Users/mas007/LLD/Creational Design Patterns"
// javac Main.java      # or: javac *.java
// java Main

// https://codewitharyan.com/system-design/low-level-design
// https://github.com/aryan-0077/CWA-LowLevelDesignCode

public class Main {
    public static void main(String[] args) {
        Vehicle vehicle1 = VehicleFactory.getVehicle("Car");
        vehicle1.start();
        vehicle1.stop();
        Vehicle vehicle2 = VehicleFactory.getVehicle("Truck");
        vehicle2.start();
        vehicle2.stop();
        Vehicle vehicle3 = VehicleFactory.getVehicle("Bike");
        vehicle3.start();
        vehicle3.stop();
    }
}