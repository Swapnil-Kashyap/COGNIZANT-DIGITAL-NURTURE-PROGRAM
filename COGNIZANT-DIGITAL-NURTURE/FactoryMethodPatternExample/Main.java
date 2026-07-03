public class Main {
    public static void main(String[] args) {
        System.out.println("--- Document Management System Startup ---\n");

        // 1. We need to work with PDFs
        DocumentFactory pdfCreator = new PdfFactory();
        pdfCreator.manageDocument();

        // 2. We need to work with Word Files
        DocumentFactory wordCreator = new WordFactory();
        wordCreator.manageDocument();

        // 3. We need to work with Excel Spreadsheets
        DocumentFactory excelCreator = new ExcelFactory();
        excelCreator.manageDocument();
    }
}
