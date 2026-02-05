package creational.prototype;

// Product interface
interface Document {
    Object clone();

    void open();
}

// Concrete Product 1
class TextDocument implements Document {

    private String textDocumentName;

    TextDocument(String textDocumentName) {
        this.textDocumentName = textDocumentName;
    }

    @Override
    public Object clone() {
        return new TextDocument(textDocumentName);
    }

    @Override
    public void open() {
        System.out.println("Opening text document..." + textDocumentName);
    }

}

// Concrete Product 2
class PdfDocument implements Document {
    private String documentName;

    PdfDocument(String documentName) {
        this.documentName = documentName;
    }

    @Override
    public Object clone() {
        return new PdfDocument(documentName);
    }

    @Override
    public void open() {
        System.out.println("Opening pdf document: " + documentName);
    }
}

// Concrete Product 3
class SpreadsheetDocument implements Document {
    private String documentName;
    SpreadsheetDocument(String documentName) {
        this.documentName = documentName;
    }
    @Override
    public Object clone() {
        return new SpreadsheetDocument(documentName);
    }
    @Override
    public void open() {
        System.out.println("Opening spreadsheet document: " + documentName);
    }
}

public class Prototype {
    public static void main(String[] args) {
        // Create original documents
        Document textDoc = new TextDocument("Report.txt");
        Document pdfDoc = new PdfDocument("Invoice.pdf");
        Document spreadsheet = new SpreadsheetDocument("Budget.xlsx");

        // Clone documents
        Document clonedText = (TextDocument) textDoc.clone();
        Document clonedPdf = (PdfDocument) pdfDoc.clone();
        Document clonedSpreadsheet = (SpreadsheetDocument) spreadsheet.clone();

        // Open original documents
        System.out.println("Original documents:");
        textDoc.open();
        pdfDoc.open();
        spreadsheet.open();
        System.out.println("\nCloned documents:");
        clonedText.open();
        clonedPdf.open();
        clonedSpreadsheet.open();

    }
}
