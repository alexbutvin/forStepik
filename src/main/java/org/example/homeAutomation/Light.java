package org.example.homeAutomation;

import org.example.homeAutomation.interfaces.Alertable;
import org.example.homeAutomation.interfaces.Controllable;

public class Light extends Device implements Controllable, Alertable {
    private boolean isOn;
    private int brightness; // 0 to 100
    private String color;
    private String alertSensitivity;

    public Light(String id, String name) {
        super(id, name, "Light");
        this.isOn = false;
        this.brightness = 50;
        this.color = "White";
        this.alertSensitivity = "Medium";
    }

    @Override
    public void turnOn() {
        this.isOn = true;
        System.out.println(getName() + ": Свет включен.");
    }

    @Override
    public void turnOff() {
        this.isOn = false;
        System.out.println(getName() + ": Свет выключен.");
    }

    @Override
    public boolean isOn() {
        return isOn;
    }

    public void setBrightness(int level) {
        if (isOn) {
            this.brightness = level;
            System.out.println(getName() + ": Яркость установлена на " + level + "%.");
        } else {
            System.out.println(getName() + ": Невозможно изменить яркость. Свет выключен.");
        }
    }

    @Override
    public void sendAlert(String message) {
        System.out.println("[" + getName() + " ALERT]: " + message + " (Чувствительность: " + alertSensitivity + ")");
    }

    @Override
    public void setAlertSensitivity(String level) {
        this.alertSensitivity = level;
    }

    @Override
    public String toString() {
        return super.toString() + ", state=" + (isOn ? "ON" : "OFF") + ", brightness=" + brightness + "%";
    }
}