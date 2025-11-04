public class SingletonChallangeDemo {
    public static void main(String[] args) {
        NewLogger logger1 = NewLogger.getInstance();
        NewLogger logger2 = NewLogger.getInstance();

        //log messages printing
        logger1.log("First message from logger1");
        logger2.log("First message from logger2");

        // check if both references point to same object
        if(logger1 == logger2){
            System.out.println("Both loggers are in same instance");
        } else {
            System.out.println("Difference instance exist");
        }
    }
}

class NewLogger {
    public static volatile NewLogger instance; //'volatile' ensures all threads see the same updated instance

    private NewLogger(){}

    //Public static method to get the single instance
    public static NewLogger getInstance(){
        if (instance == null){
            synchronized (NewLogger.class){
                if(instance == null){
                    instance = new NewLogger();
                }
            }
        }
        return instance;
    }


//method to demonstrate Singleton usage
public void log(String message) {
    System.out.println("[" + java.time.LocalDateTime.now() + "]" + message);
}
}