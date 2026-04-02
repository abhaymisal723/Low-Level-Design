public class SuzukiFactory implements VehicleFactory {
    public Vehicle createVehicle() {
        return new Suzuki();
    }
}