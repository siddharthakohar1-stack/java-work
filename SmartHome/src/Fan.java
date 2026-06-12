class Fan implements SmartDevice {

    @Override
    public void turnOn() {
        System.out.println("Fan is turned ON.");
    }
    @Override
    public void turnoff() {
        System.out.println("Fan is turned OFF.");
    }
}
