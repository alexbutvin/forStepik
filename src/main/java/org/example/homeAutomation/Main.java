package org.example.homeAutomation;

import org.example.homeAutomation.exceptions.DeviceNotFoundException;

public class Main {
    public static void main(String[] args) {
        HomeAutomationSystem system = new HomeAutomationSystem();

        System.out.println("=== Демонстрация работы системы ===");

        // a. Создание и добавление устройств
        Light livingRoomLight = new Light("L001", "Люстра в гостиной");
        livingRoomLight.setAlertSensitivity("High");

        Thermostat hallThermostat = new Thermostat("T001", "Термостат в холле");

        system.addDevice(livingRoomLight);
        system.addDevice(hallThermostat);

        // b. Демонстрация функционала

        // 1. Вывод списка
        system.listAllDevices();

        // 2. Включение устройств (Controllable)
        System.out.println("\n=== Управление питанием ===");
        system.turnDeviceOn("L001");
        system.turnDeviceOn("T001");

        // Попытка включить несуществующее устройство (Обработка исключений)
        system.turnDeviceOn("UNKNOWN_ID");

        // 3. Измерение и установка значений (Measurable)
        System.out.println("\n=== Измерение характеристик ===");
        // Установка температуры
        system.setDeviceMeasure("T001", 24.5);
        // Попытка установить температуру у лампы (ошибка типа)
        system.setDeviceMeasure("L001", 100);

        // 4. Отправка предупреждений (Alertable)
        System.out.println("\n=== Система оповещений ===");
        system.triggerDeviceAlert("L001", "Обнаружено движение в темноте!");
        // Попытка отправить алерт термостату (ошибка типа)
        system.triggerDeviceAlert("T001", "Перегрев!");

        // 5. Удаление устройства
        System.out.println("\n=== Удаление устройства ===");
        try {
            system.removeDevice("L001");
            system.listAllDevices();
            // Повторная попытка удаления (вызовет исключение)
            system.removeDevice("L001");
        } catch (DeviceNotFoundException e) {
            System.err.println("Ошибка при удалении: " + e.getMessage());
        }
    }
}
