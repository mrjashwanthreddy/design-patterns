package creational.singleton;

public class StaticBlockSingleton {
    // static member of the class
    private static StaticBlockSingleton instance;

    // private constructor
    private StaticBlockSingleton() {
    }

    // static block to initialize the instance
    static {
        try {
            instance = new StaticBlockSingleton();
        } catch (Exception e) {
            System.out.println("Exception occured in creating singleton instance");
        }
    }

    // static method to get the instance
    public static StaticBlockSingleton getInstance() {
        return instance;
    }
}
