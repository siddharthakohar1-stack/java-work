// Siddhartha Kohar
//116234

public class ThermostatClass {

    int currentTemp;
    int targetTemp;
    String mode = "Standby";

    // Constructor
    public ThermostatClass(int temp) {
        currentTemp = temp;
    }

    // Set target temperature
    public void setTargetTemp(int target) {
        targetTemp = target;

        if (target > currentTemp) {
            mode = "Heating";
        }
        else if (target < currentTemp) {
            mode = "Cooling";
        }
        else {
            mode = "Standby";
        }
        System.out.println("Mode: " + mode);
    }
    // Run thermostat
    public void runThermostat() {
        while (currentTemp != targetTemp) {

            if (mode.equals("Heating")) {
                currentTemp++;
                System.out.println("Current Temp: " + currentTemp);
            }
            else if (mode.equals("Cooling")) {
                currentTemp--;
                System.out.println("Current Temp: " + currentTemp);
            }
        }
        System.out.println("Target temperature reached!");
        mode = "Standby";
    }
    public static void main(String[] args) {
        ThermostatClass thermostat = new ThermostatClass(70);
        thermostat.setTargetTemp(75);
        thermostat.runThermostat();
    }
}