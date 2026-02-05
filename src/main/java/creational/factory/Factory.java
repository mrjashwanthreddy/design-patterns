package creational.factory;

// product class
interface Document {
    void open();

    void save();

    void close();
}

// Concrete Products
class TextDocument implements Document {
    @Override
    public void open() {
        System.out.println("Opening text document...");
    }

    @Override
    public void save() {
        System.out.println("Saving text document...");
    }

    @Override
    public void close() {
        System.out.println("Closing text document...");
    }
}

class SpreadsheetDocument implements Document {
    @Override
    public void open() {
        System.out.println("Opening spreadsheet document...");
    }

    @Override
    public void save() {
        System.out.println("Saving spreadsheet document...");
    }

    @Override
    public void close() {
        System.out.println("Closing spreadsheet document...");
    }
}

// Creator Class
abstract class Application {
    // Factory method
    protected abstract Document createDocument();

    // Other methods using the product
    public void newDocument() {
        Document doc = createDocument();
        doc.open();
        doc.save();
        doc.close();
    }
}

// Concrete Creator Classes
class TextApplication extends Application {
    @Override
    protected Document createDocument() {
        return new TextDocument();
    }
}

class SpreadsheetApplication extends Application {
    @Override
    protected Document createDocument() {
        return new SpreadsheetDocument();
    }
}

public class Factory {
    public static void main(String[] args) {
        Application app;

        // Depending on the type, create the appropriate application
        String type = "spreadsheet"; // This could be determined at runtime
        if (type.equals("text")) {
            app = new TextApplication();
        } else {
            app = new SpreadsheetApplication();
        }

        // Use the factory method to create a document
        app.newDocument(); //  Output: Opening text document...
    }
}
