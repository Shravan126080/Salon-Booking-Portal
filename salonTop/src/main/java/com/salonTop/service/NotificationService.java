package com.salonTop.service;

public interface NotificationService {
    void sendAppointmentConfirmation(String customerEmail, String customerName, String serviceName, String appointmentTime);
    void sendAppointmentCancellation(String customerEmail, String customerName, String serviceName, String appointmentTime);
    void sendAppointmentReschedule(String customerEmail, String customerName, String serviceName, String appointmentTime);
}
