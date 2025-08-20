// File: SmartDevice.java
// Demonstrates using `super` to call a parent class method overridden in SmartDevice.

class Device {
    public void displayInfo() {
        System.out.println("This is a basic device.");
    }

    public void turnOn() {
        System.out.println("Device is turning on...");
    }
}

public class SmartDevice extends Device {

    // Override displayInfo and call parent's version using super
    @Override
    public void displayInfo() {
        super.displayInfo(); // call parent method
        System.out.println("This is a smart device with advanced features.");
    }

    // Override another method to show the pattern again
    @Override
    public void turnOn() {
        super.turnOn(); // call parent method first
        System.out.println("SmartDevice is connecting to Wi-Fi and syncing settings...");
    }

    // Entry point
    public static void main(String[] args) {
        SmartDevice sd = new SmartDevice();
        sd.displayInfo();
        sd.turnOn();
    }
}
