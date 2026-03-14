package smarthome;

public class SmartTV extends SmartDevice implements Controllable {
    private int volume;

    public SmartTV(String name, RoomType room) {
        super(name, room);
        this.volume = 30;
    }

    @Override
    public void increaseValue() {
        if (isOn) {
            volume = Math.min(100, volume + 1);
            System.out.println(name + " volume increased to " + volume);
        }

    }

    @Override
    public void decreaseValue() {
        if (isOn) {
            volume = Math.max(0, volume - 5);
            System.out.println(name + " volume decreased to " + volume);
        }
    }

    @Override
    public String getStatus() {
        return "SmartTV: " + name + " (" + room + ") - " +
                (isOn ? "ON, volume: " + volume : "OFF");
    }
}
