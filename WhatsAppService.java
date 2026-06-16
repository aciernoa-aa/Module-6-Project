/**
     * Demonstrates the Flexible Notification System.
     * Alivia Acierno
     * CSC6301
     * Module 5
     */

public class WhatsAppService implements NotificationMedium {

    /**
     * Sends a WhatsApp notification.
     * 
     * @param message The message to send.
     */
    @Override
    public void send(String message) {
        System.out.println("[WhatsApp] Sending message: " + message);
    }
}