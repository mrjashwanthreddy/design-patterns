package creational.singleton;

public class ThreadSafeSingleton {
    // static member of the class
    private static ThreadSafeSingleton instance;

    // private constructor
    private ThreadSafeSingleton() {
    }

    // synchronized method to initialize the instance
    public static synchronized ThreadSafeSingleton getInstance() {
        // check if instance is null
        if (instance == null) {
            System.out.println(" Creating singleton instance");
            // if null, create a new instance
            instance = new ThreadSafeSingleton();
        }
        // return the instance, either newly created or existing
        System.out.println(" Returning singleton instance ");
        return instance;
    }
}
