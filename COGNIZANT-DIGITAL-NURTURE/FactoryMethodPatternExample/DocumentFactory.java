// DocumentFactory.java
public abstract class DocumentFactory {
    // This is the core Factory Method
    public abstract Document createDocument();

    // Factories can also contain business logic that relies on the product
    public void manageDocument() {
        Document doc = createDocument(); // Call the factory method
        doc.open();
        doc.save();
        System.out.println("Document management lifecycle completed.\n");
    }
}