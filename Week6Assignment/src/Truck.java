//Siddhartha Kohar - 116234
// Truck Subclass
class Truck extends Vehicle {
    private double payloadCapacity;

    public Truck(String make, String model, int year, double payloadCapacity) {
        this.make = make;
        this.model = model;
        this.year = year;
        this.payloadCapacity = payloadCapacity;
    }

    @Override
    public void startEngine() {
        System.out.println("Heavy duty diesel engine starting loudly!");
    }
}
