class OldPrinter {
    public void printText(String text) {
        System.out.println(text);
    }
}

interface NewPrinter {
    void print(String text);
}

class PrinterAdapter implements NewPrinter {
    private OldPrinter oldPrinter;
    public PrinterAdapter(OldPrinter oldPrinter) { this.oldPrinter = oldPrinter; }
    public void print(String text) {
        oldPrinter.printText(text);
    }
}

public class AdapterExample {
    public static void main(String[] args) {
        OldPrinter oldPrinter = new OldPrinter();
        NewPrinter adapter = new PrinterAdapter(oldPrinter);
        adapter.print("Hello via adapter!");
    }
}