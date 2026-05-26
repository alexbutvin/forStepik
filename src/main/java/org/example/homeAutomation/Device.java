package org.example.homeAutomation;

abstract class Device {
    private String id;
    private String name;
    private String type;

    public Device(String id, String name, String type) {
        this.id = id;
        this.name = name;
        this.type = type;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    @Override
    public String toString() {
        return "Device{id='" + id + "', name='" + name + "', type='" + type + "'}";
    }
}
