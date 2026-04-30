
// Abstract Template
abstract class DataMiner {
    public final void processFile() {
        openFile();
        extractData();
        parseData();
        analyzeData();
        sendReport();
    }

    abstract void openFile();
    abstract void extractData();
    abstract void parseData();

    void analyzeData() {
        System.out.println("Analyzing data generically...");
    }

    void sendReport() {
        System.out.println("Sending report...");
    }
}

// Concrete Implementations
class PDFDataMiner extends DataMiner {
    public void openFile() { System.out.println("Opening PDF file"); }
    public void extractData() { System.out.println("Extracting text from PDF"); }
    public void parseData() { System.out.println("Parsing PDF structure"); }
}

class CSVDataMiner extends DataMiner {
    public void openFile() { System.out.println("Opening CSV file"); }
    public void extractData() { System.out.println("Extracting rows from CSV"); }
    public void parseData() { System.out.println("Parsing CSV columns"); }
}

public class TemplateMethodExample {
    public static void main(String[] args) {
        System.out.println("--- Processing PDF ---");
        DataMiner pdfMiner = new PDFDataMiner();
        pdfMiner.processFile();

        System.out.println("\n--- Processing CSV ---");
        DataMiner csvMiner = new CSVDataMiner();
        csvMiner.processFile();
    }
}
