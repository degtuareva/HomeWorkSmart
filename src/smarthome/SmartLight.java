package smarthome;

public class SmartLight extends SmartDevice implements Controllable {
    private int brightness;

    public SmartLight(String name, RoomType room) {
        super(name, room);
    }

    @Override
    public void increaseValue() {
        if (isOn) {
            brightness = Math.min(100, brightness + 10);
            System.out.println(name + " brightness increased to " + brightness + "%");

        }

    }

    @Override
    public void decreaseValue() {
        if (isOn) {
            brightness = Math.max(0, brightness - 10);
            System.out.println(name + " brightness decreased to " + brightness + "%");
        }
    }
        @Override
        public String getStatus () {
            return "SmartLight: " + name + " (" + room + ") - " +
                    (isOn ? "ON, brightness: " + brightness + "%" : "OFF");

        }
    }

