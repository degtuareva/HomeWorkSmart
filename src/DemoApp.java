import coffeeshop.Coffee;
import coffeeshop.CoffeeShop;
import coffeeshop.Pastry;
import coffeeshop.Tea;
import smarthome.Controllable;
import smarthome.RoomType;
import smarthome.SmartDevice;
import smarthome.SmartHome;
import smarthome.SmartLight;
import smarthome.SmartTV;
import smarthome.SmartThermostat;
import taskmaster.Project;
import taskmaster.Task;
import taskmaster.TaskManager;
import taskmaster.TaskStatus;

import java.util.Arrays;
import java.util.Date;
import java.util.List;

public class DemoApp {
    public static void main(String[] args) {
        // Задача 1 - Smart Home
        System.out.println("=== SMART HOME DEMO ===");
        SmartHome home = new SmartHome();
        home.addDevice(new SmartLight("Living Room Light", RoomType.LIVING_ROOM));
        home.addDevice(new SmartThermostat("Bedroom Thermostat", RoomType.BEDROOM));
        home.addDevice(new SmartTV("Office TV", RoomType.OFFICE));

        home.turnOnAll();
        List<SmartDevice> devices = home.devices; // для доступа к устройствам
        ((Controllable) devices.get(0)).increaseValue();
        home.printStatus();

        // Задача 2 - Coffee Shop
        System.out.println("\n=== COFFEE SHOP DEMO ===");
        CoffeeShop shop = new CoffeeShop();
        shop.addToMenu(new Coffee("Espresso", 3.0, 5));
        shop.addToMenu(new Tea("Green Tea", 2.5, "Green"));
        shop.addToMenu(new Pastry("Croissant", 2.0, "Chocolate"));

        shop.printMenu();
        shop.placeOrder(Arrays.asList(shop.menu.get(0), shop.menu.get(1)));

        System.out.println("Total revenue: $" + shop.getTotalRevenue());
        System.out.println("Stats: " + CoffeeShop.CoffeeShopStats.getTotalOrders() +
                " orders, " + CoffeeShop.CoffeeShopStats.getTotalItems() + " items");
        // Задача 3 - TaskMaster
        System.out.println("\n=== TASK MASTER ===");

        TaskManager manager = new TaskManager();  // taskmaster.TaskManager

        Project project1 = new Project("TaskMaster v1.0");
        project1.addTask(new Task("Design UI", "Create wireframes", new Date(), TaskStatus.TODO));
        project1.addTask(new Task("Backend API", "Implement REST endpoints", new Date(), TaskStatus.IN_PROGRESS));

        manager.addProject(project1);       // исправлено: project1
        manager.displayAllProjects();

        project1.sortTasks("duedate");
        project1.start();
    }
}