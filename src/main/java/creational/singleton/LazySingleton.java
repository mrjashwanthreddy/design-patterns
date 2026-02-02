package creational.singleton;

public class LazySingleton {
    private static LazySingleton instance;

    // private constructor
    private LazySingleton() {
    }

    // static method to get the instance
    public static LazySingleton getInstance() {
        if (instance == null) {
            System.out.println(" Creating singleton instance");
            instance = new LazySingleton();
        }
        System.out.println(" Returning singleton instance ");
        return instance;
    }

}
