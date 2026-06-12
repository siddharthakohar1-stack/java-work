//Subclass implementing both
class ColdBox extends StorageUnit implements Refrigerated {
    int currentTemperature;

    ColdBox(int id, double capacity, int initialTemp) {
        super(id, capacity);
        this.currentTemperature = initialTemp;
    }

    public void adjustTemp(int t) {
        this.currentTemperature = t;
        System.out.println("ColdBox " + id + " temperature adjusted to: " + t + "°C");
    }
}
