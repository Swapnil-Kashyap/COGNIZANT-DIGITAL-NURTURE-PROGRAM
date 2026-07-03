// ExcelDocument.java
public class ExcelDocument implements Document {
    @Override
    public void open() {
        System.out.println("Opening Excel Spreadsheet (.xlsx) and calculating formulas...");
    }

    @Override
    public void save() {
        System.out.println("Saving Excel Spreadsheet data rows.");
    }
}
