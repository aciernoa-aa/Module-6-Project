import java.util.ArrayList;

/**
 * Manages notifications and keeps a log of messages sent.
 * Alivia Acierno
 * CSC6301
 * Module 4
 * Generative AI usage: I used this tool to help debug and correct any spelling errors that led to bugs.
 * It was also used to fix any formatting issues.
 * I reviewed, tested, and executed the final code. 
 */

public class AlertSystem {

    private NotificationMedium medium;
    private ArrayList<String> messageLog;
    
    /**
     * Creates an AlertSystem with the specified medium;
     * 
     * @param medium Initial notification medium.
     */

    public AlertSystem(NotificationMedium medium) {
        this.medium = medium;
        messageLog = new ArrayList<>();
    }

    /**
     * Changes the notification medium.
     * 
     * @param medium The new notification medium.
     */

    public void setMedium(NotificationMedium medium) {
        this.medium = medium;
    }

    /**
     * Sends a notification and records it in the log.
     * 
     * @param message The messsage to send.
     */

    public void notifyUser(String message) {
        medium.send(message);
        messageLog.add(message);
    }

    /**
     * Displays all messages sent during the session.
     * 
     */

    public void displayLog() {
        System.out.println("\nNotification Log:");

        for (String message : messageLog) {
            System.out.println(message);
        
        }
    }
}
