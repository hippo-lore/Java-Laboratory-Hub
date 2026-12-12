package ua.nubip.kn24003p.lab6;

public class Engine {
    private String type;
    private double power;
    private double volume;
    private boolean running;

    public Engine() { this("Бензиновий", 150.0, 2.0); }
    public Engine(String type, double power, double volume) {
        this.type = type;
        this.power = power;
        this.volume = volume;
        this.running = false;
    }
    public void start() { running = true; }
    public void stop() { running = false; }
    public boolean isRunning() { return running; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public double getPower() { return power; }
    public double getVolume() { return volume; }
    public void showInfo() {
        System.out.printf("Двигун: %s, %.1f к.с., %.1f л, стан=%s%n",
            type, power, volume, running ? "працює" : "зупинено");
    }
}
