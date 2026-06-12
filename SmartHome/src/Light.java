class Light implements SmartDevice {

    @Override
    public void turnOn() {
        System.out.println("Light is turned ON.");
    }

    @Override
    public void turnoff() {
        System.out.println("Light is turned OFF.");
    }
}

