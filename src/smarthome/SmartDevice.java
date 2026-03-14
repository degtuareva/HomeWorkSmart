package smarthome;

public abstract class SmartDevice {
    protected String name;
    protected boolean isOn;
    protected RoomType room;

    public SmartDevice(String name, RoomType room) {
        this.name = name;
        this.room = room;
        this.isOn = false;
    }

    public final void turnOn() {
        this.isOn = true;
        System.out.println(name + " in " + room + " turned ON");
    }

    public final void turnOff() {
        this.isOn = false;
        System.out.println(name + " in " + room + " turned OFF");
    }

    public abstract String getStatus();

    public String getName() {
        return name;
    }

    public boolean isOn() {
        return isOn;
    }

    public RoomType getRoom() {
        return room;
    }
}
