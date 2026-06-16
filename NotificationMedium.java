/**
 * Defines contract for all notification services.
 * Alivia Acierno
 * CSC6301
 * Module 4
 */

public interface NotificationMedium {

    /**
     * Sends notification message.
     * 
     * @param message The message to send.
     */
    void send(String message);
}