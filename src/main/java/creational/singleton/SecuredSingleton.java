package creational.singleton;

public class SecuredSingleton {
    /*
        Addressing potential issues that can arise such as,
        1. multiple instances created through reflection - Throw an exception if reflection is used to create a new instance.
        2. serialization/deserialization - Override the readResolve method to ensure that deserialization returns the same instance.
        3. cloning - Override the clone method and throw a CloneNotSupportedException
        4. multi-threading - Use a synchronized method or a double-checked locking mechanism to ensure that only one thread can create an instance
     */

    // Static variable to hold the single instance of the class
    // Using 'volatile' to ensure visibility of changes to 'instance' across threads
    private static volatile SecuredSingleton instance;

    // Private constructor to prevent instantiation from outside
    private SecuredSingleton() {
        // Guard clause to prevent reflection-based instantiation
        if (instance != null) {
            throw new RuntimeException("Use getInstance() method to create");
        }
        System.out.println("Singleton instance created");
    }

    // Method to maintain singleton property during deserialization
    protected Object readResolve() {
        return getInstance();
    }

    // Prevent cloning of the singleton instance
    @Override
    protected Object clone() throws CloneNotSupportedException {
        throw new CloneNotSupportedException("Singleton, cannot be cloned");
    }

    // Static method to get the single instance of the class
    public static SecuredSingleton getInstance() {
        // First check for existing instance without synchronization for performance
        if (instance == null) {
            // Synchronize on the class to ensure thread safety during instantiation
            synchronized (SecuredSingleton.class) {
                // Double-checked locking to avoid unnecessary synchronization
                if (instance == null) {
                    System.out.println("Creating first instance");
                    instance = new SecuredSingleton();
                }
            }
        }
        System.out.println("Fetching existing instance");
        return instance;
    }

    public static void main(String[] args) throws CloneNotSupportedException {
        // Get the only object available (first call will create the instance)
        SecuredSingleton singleton1 = SecuredSingleton.getInstance(); // Output: Creating first instance, Singleton instance created

        // Get the instance again (will not create a new instance)
        SecuredSingleton singleton2 = SecuredSingleton.getInstance(); // Output: Fetching instance

        // Check if both references point to the same instance
        System.out.println("Are both instances the same? " + (singleton1 == singleton2)); // Output: Are both instances the same? true

        // verify cloning an instance should throw error!
        // SecuredSingleton singleton3 = (SecuredSingleton) SecuredSingleton.getInstance().clone();
    }
}
