package org.example.homeAutomation.interfaces;

public interface Alertable {
    void sendAlert(String message);
    void setAlertSensitivity(String level);
}