package creational.singleton;

public class EagerSingleton {

    // static member of the class
    private static final EagerSingleton instance = new EagerSingleton();

    // private constructor
    private EagerSingleton() {
    }

    // static method to get the instance
    public static EagerSingleton getInstance() {
        return instance;
    }

}