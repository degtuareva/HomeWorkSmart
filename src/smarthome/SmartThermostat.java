package smarthome;

public class SmartThermostat extends SmartDevice implements Controllable {
    private int temperature;

    public SmartThermostat(String name, RoomType room) {
        super(name, room);
        this.temperature = 22;

    }

    @Override
    public void increaseValue() {
        if (isOn) {
            temperature = Math.min(22, temperature + 1);
            System.out.println(name + " temperature increased to " + temperature + "°C");
        }

    }

    @Override
    public void decreaseValue() {
        if (isOn) {
            temperature = Math.max(16, temperature - 1);
            System.out.println(name + " temperature decreased to " + temperature + "°C");
        }

    }

    @Override
    public String getStatus() {
        return "SmartThermostat: " + name + " (" + room + ") - " +
                (isOn ? "ON, temperature: " + temperature + "°C" : "OFF");
    }
}