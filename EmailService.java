/**
 * Sends notifications through email.
 * Alivia Acierno
 * CSC6301
 * Module 4
 */
public class EmailService implements NotificationMedium {

    /**
     * Sends email notification
     * 
     * @param message The message to send.
     */
    @Override
    public void send(String message) {
        System.out.println("EMAIL SENT SUCCESSFULLY: " + message);
    }
}
