public class SingletonDemo {
    public static void main(String[] args){
        Logger logger1 = Logger.getInstance();
        Logger logger2 = Logger.getInstance();

        // Get two references
        logger1.log("First message from logger1");
        logger2.log("Second message from logger2");


        //Check if both references point to the same instance
        if (logger1 == logger2) {
            System.out.println("Both loggers are the same instance!");
        } else {
            System.out.println("Different instances exist (not a Singleton).");
        }

    }
}
// Logger class implemented using the Singleton Pattern
class Logger {

    private static Logger instance; //A static variable to hold the single instance of Logger

    private Logger(){

    }

    public static Logger getInstance() { //Public static method to provide access to the single instance

        if (instance == null){
            instance = new Logger();
        }
        return instance; // Return the same instance every time
    }

    public void log(String message){
        System.out.println("[" + java.time.LocalDateTime.now() + "]" + message);
    }
}