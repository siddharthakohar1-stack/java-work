//Siddhartha Kohar - 116234
// Test Class
public class TestClass {
    public static void main(String[] args) {

        Truck truck = new Truck("Ford", "F-150", 2023, 1200.5);
        ElectricCar electricCar = new ElectricCar("Tesla", "Model 3", 2024, 500);

        System.out.println("Truck: " + truck.make + " " + truck.model);
        truck.startEngine();

        System.out.println();

        System.out.println("Electric Car: " + electricCar.make + " " + electricCar.model);
        electricCar.startEngine();
    }
}