/**
 * Sends notifications through SMS.
 * Alivia Acierno
 * CSC6301
 * Module 4
 */
public class SMSService implements NotificationMedium {
    /**
     * Sends an SMS notification.
     * 
     * @param message The message to send.
     */
    @Override
    public void send(String message) {
        System.out.println("SMS SENT SUCCESSFULLY: " + message);
    }
}