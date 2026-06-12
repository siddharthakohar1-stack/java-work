public class MainMethod {
    static void main(String[] args) {
        SmartDevice fan = new Fan();
        SmartDevice light = new Light();

        fan.turnOn();
        fan.turnoff();

        light.turnOn();
        light.turnoff();
    }
}