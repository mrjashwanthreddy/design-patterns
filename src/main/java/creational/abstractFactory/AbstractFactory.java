package creational.abstractFactory;

// Abstract Factory Pattern for creating UI components (like Buttons, TextField, etc.) with either a light or dark theme
// Abstract Product: Button
interface Button {
    void display();
}

// Concrete Product: Light button
class LightButton implements Button {
    @Override
    public void display() {
        System.out.println("Light Button");
    }
}

// Concrete Product: Dark button
class DarkButton implements Button {
    @Override
    public void display() {
        System.out.println("Dark Button");
    }
}

// Abstract Product: TextField
interface TextField {
    void display();
}

// Concrete Product: LightTextField
class LightTextField implements TextField {
    public void display() {
        System.out.println("Displaying Light Text Field");
    }
}

// Concrete Product: DarkTextField
class DarkTextField implements TextField {
    public void display() {
        System.out.println("Displaying Dark Text Field");
    }
}

// we need to create an abstract factory interface with a set of methods to return abstract product.
// Abstract Factory: UIFactory
interface UIFactory {
    Button createButton();

    TextField createTextField();
}

// Concrete Factory: LightUIFactory
class LightUIFactory implements UIFactory {
    public Button createButton() {
        return new LightButton();
    }

    public TextField createTextField() {
        return new LightTextField();
    }
}

// Concrete Factory: DarkUIFactory
class DarkUIFactory implements UIFactory {
    public Button createButton() {
        return new DarkButton();
    }

    public TextField createTextField() {
        return new DarkTextField();
    }
}

// Client Code
public class AbstractFactory {
    public static void main(String[] args) {
        // Choose Light Theme
        UIFactory lightFactory = new LightUIFactory();
        Button lightButton = lightFactory.createButton();
        TextField lightTextField = lightFactory.createTextField();

        lightButton.display(); // Output: Displaying Light Button
        lightTextField.display(); // Output: Displaying Light Text Field


        // Choose Dark Theme
        UIFactory darkFactory = new DarkUIFactory();
        Button darkButton = darkFactory.createButton();
        TextField darkTextField = darkFactory.createTextField();

        darkButton.display(); // Output: Displaying Dark Button
        darkTextField.display(); // Output: Displaying Dark Text Field
    }
}
