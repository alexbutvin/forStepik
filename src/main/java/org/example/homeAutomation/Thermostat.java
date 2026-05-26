package org.example.homeAutomation;

import org.example.homeAutomation.interfaces.Controllable;
import org.example.homeAutomation.interfaces.Measurable;

public class Thermostat extends Device implements Controllable, Measurable {
    private boolean isOn;
    private double currentTemperature;
    private double targetTemperature;
    private String mode; // "Heating", "Cooling", "Off"

    public Thermostat(String id, String name) {
        super(id, name, "Thermostat");
        this.isOn = false;
        this.currentTemperature = 20.0;
        this.targetTemperature = 22.0;
        this.mode = "Off";
    }

    @Override
    public void turnOn() {
        this.isOn = true;
        this.mode = "Heating"; // По умолчанию
        System.out.println(getName() + ": Термостат активирован.");
    }

    @Override
    public void turnOff() {
        this.isOn = false;
        this.mode = "Off";
        System.out.println(getName() + ": Термостат деактивирован.");
    }

    @Override
    public boolean isOn() {
        return isOn;
    }

    @Override
    public double getMeasure() {
        return currentTemperature;
    }

    @Override
    public void setMeasure(double value) {
        this.targetTemperature = value;
        System.out.println(getName() + ": Установлена целевая температура " + value + "°C.");
    }

    @Override
    public String getMeasureUnit() {
        return "°C";
    }

    @Override
    public String toString() {
        return super.toString() + ", state=" + (isOn ? "ON" : "OFF") +
                ", currentTemp=" + currentTemperature + getMeasureUnit() +
                ", targetTemp=" + targetTemperature + getMeasureUnit();
    }
}