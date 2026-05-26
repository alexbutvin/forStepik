package org.example.homeAutomation;

import org.example.homeAutomation.exceptions.DeviceNotFoundException;
import org.example.homeAutomation.interfaces.Alertable;
import org.example.homeAutomation.interfaces.Controllable;
import org.example.homeAutomation.interfaces.Measurable;

import java.util.HashMap;
import java.util.Map;

public class HomeAutomationSystem {
    // Используем Map для быстрого поиска по ID
    private Map<String, Device> devices;

    public HomeAutomationSystem() {
        this.devices = new HashMap<>();
    }

    // Добавление устройства
    public void addDevice(Device device) {
        devices.put(device.getId(), device);
        System.out.println("Устройство добавлено: " + device.getName());
    }

    // Удаление устройства
    public void removeDevice(String id) throws DeviceNotFoundException {
        if (devices.containsKey(id)) {
            Device removed = devices.remove(id);
            System.out.println("Устройство удалено: " + removed.getName());
        } else {
            throw new DeviceNotFoundException("Устройство с ID " + id + " не найдено.");
        }
    }

    // Поиск устройства
    public Device getDevice(String id) throws DeviceNotFoundException {
        Device device = devices.get(id);
        if (device == null) {
            throw new DeviceNotFoundException("Устройство с ID " + id + " не найдено.");
        }
        return device;
    }

    // Операция: Включить устройство (если оно Controllable)
    public void turnDeviceOn(String id) {
        try {
            Device device = getDevice(id);
            if (device instanceof Controllable) {
                ((Controllable) device).turnOn();
            } else {
                System.out.println("Устройство " + device.getName() + " не поддерживает управление питанием.");
            }
        } catch (DeviceNotFoundException e) {
            System.err.println("Ошибка: " + e.getMessage());
        }
    }

    // Операция: Выключить устройство
    public void turnDeviceOff(String id) {
        try {
            Device device = getDevice(id);
            if (device instanceof Controllable) {
                ((Controllable) device).turnOff();
            }
        } catch (DeviceNotFoundException e) {
            System.err.println("Ошибка: " + e.getMessage());
        }
    }

    // Операция: Установить значение (если оно Measurable)
    public void setDeviceMeasure(String id, double value) {
        try {
            Device device = getDevice(id);
            if (device instanceof Measurable) {
                ((Measurable) device).setMeasure(value);
            } else {
                System.out.println("Устройство " + device.getName() + " не поддерживает измерение значений.");
            }
        } catch (DeviceNotFoundException e) {
            System.err.println("Ошибка: " + e.getMessage());
        }
    }

    // Операция: Отправить предупреждение (если оно Alertable)
    public void triggerDeviceAlert(String id, String message) {
        try {
            Device device = getDevice(id);
            if (device instanceof Alertable) {
                ((Alertable) device).sendAlert(message);
            } else {
                System.out.println("Устройство " + device.getName() + " не поддерживает отправку уведомлений.");
            }
        } catch (DeviceNotFoundException e) {
            System.err.println("Ошибка: " + e.getMessage());
        }
    }

    // Вывод списка всех устройств
    public void listAllDevices() {
        System.out.println("\n--- Список устройств в системе ---");
        if (devices.isEmpty()) {
            System.out.println("Система пуста.");
        } else {
            for (Device d : devices.values()) {
                System.out.println(d);
            }
        }
        System.out.println("-----------------------------------");
    }
}
