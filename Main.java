/**
     * Demonstrates the Flexible Notification System.
     * Manages notifications and keeps a log of messages sent.
     * Alivia Acierno
     * CSC6301
     * Module 4
     * Prompt Used:
     * Create a WhatsAppService class that implements NotificationMedium.
     * 
     * Ensuring Compatibility:
     * I verifiedthat the class used the existing send(String message) method
     * from NotificationMedium interface and that it was compatibile.
     * 
     * JavaDoc edits:
     * Reviewed the JavaDocs and made small adjustments to be as consistent as possible.
     * 
     * Generative AI usage: I used this tool to help debug and correct any spelling errors that led to bugs.
     * It was also used to fix any formatting issues.
     * I reviewed, tested, and executed the final code. 
     */

    public class Main {

        /**
        * Program entry point
        * 
        * @param args Command-line arguments.
        */
       public static void main(String[] args) {

        AlertSystem alertSystem = new AlertSystem(new EmailService());

        alertSystem.notifyUser("Welcome to The Notification System.");
        alertSystem.notifyUser("System maintenance is scheduled to begin at 8:00 PM.");

        alertSystem.setMedium(new SMSService());

        alertSystem.notifyUser("Reminder! Maintenance is scheduled to begin in 30 minutes.");
        alertSystem.notifyUser("Maintenance is now in progress.");

        alertSystem.setMedium(new WhatsAppService());

        alertSystem.notifyUser("This is a WhatsApp test message.");

        alertSystem.displayLog();
    }
}