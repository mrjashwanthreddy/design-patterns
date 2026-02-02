package creational.singleton;

public class SingletonVerifier {
    public static void main(String[] args) {
        // verify instances are one time generated or duplicates
        EagerSingleton eagerSingleton1 = EagerSingleton.getInstance();
        EagerSingleton eagerSingleton2 = EagerSingleton.getInstance();
        System.out.println(" EagerSingleton 1 and 2 are same instance: " + (eagerSingleton1 == eagerSingleton2));

        LazySingleton lazySingleton1 = LazySingleton.getInstance();
        LazySingleton lazySingleton2 = LazySingleton.getInstance();
        System.out.println(" LazySingleton 1 and 2 are same instance: " + (lazySingleton1 == lazySingleton2));

        StaticBlockSingleton staticBlockSingleton1 = StaticBlockSingleton.getInstance();
        StaticBlockSingleton staticBlockSingleton2 = StaticBlockSingleton.getInstance();
        System.out.println(" StaticBlockSingleton 1 and 2 are same instance: " + (staticBlockSingleton1 == staticBlockSingleton2));

        ThreadSafeSingleton threadSafeSingleton1 = ThreadSafeSingleton.getInstance();
        ThreadSafeSingleton threadSafeSingleton2 = ThreadSafeSingleton.getInstance();
        System.out.println(" ThreadSafeSingleton 1 and 2 are same instance: " + (threadSafeSingleton1 == threadSafeSingleton2));

        EnumSingleton enumSingleton1 = EnumSingleton.INSTANCE;
        EnumSingleton enumSingleton2 = EnumSingleton.INSTANCE;
        System.out.println(" EnumSingleton 1 and 2 are same instance: " + (enumSingleton1 == enumSingleton2));
    }
}
