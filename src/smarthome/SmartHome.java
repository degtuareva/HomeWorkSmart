package smarthome;

import java.util.ArrayList;
import java.util.List;

public class SmartHome {
    public List<SmartDevice> devices = new ArrayList<>();


    public void addDevice(SmartDevice device) {
        devices.add(device);
        HomeStats.incrementTotalDevices();
    }

    public void turnOnAll() {
        for (SmartDevice device : devices) {
            device.turnOn();
        }
    }

    public void turnOffAll() {
        for (SmartDevice device : devices) {
            device.turnOff();
        }
    }

    public void printStatus() {
        for (SmartDevice device : devices) {
            System.out.println(device.getStatus());
        }
        System.out.println("Total devices: " + HomeStats.getTotalDevices());
        System.out.println("Active devices: " + HomeStats.getActiveDevices());
    }

    public int getActiveDevicesCount() {
        int count = 0;
        for (SmartDevice device : devices) {
            if (device.isOn()) count++;
        }
        HomeStats.setActiveDevices(count);
        return count;
    }

    public static class HomeStats {
        private static int totalDevices = 0;
        private static int activeDevices = 0;

        public static void incrementTotalDevices() {
            totalDevices++;
        }

        public static int getTotalDevices() {
            return totalDevices;
        }

        public static int getActiveDevices() {
            return activeDevices;
        }

        public static void setActiveDevices(int count) {
            activeDevices = count;
        }
    }
}
