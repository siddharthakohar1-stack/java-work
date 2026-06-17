//Siddhartha Kohar - 116234
// ElectricCar Subclass
class ElectricCar extends Vehicle {
    private int batteryRange;

    public ElectricCar(String make, String model, int year, int batteryRange) {
        this.make = make;
        this.model = model;
        this.year = year;
        this.batteryRange = batteryRange;
    }

    @Override
    public void startEngine() {
        System.out.println("Silent electric motor activated.");
    }
}
