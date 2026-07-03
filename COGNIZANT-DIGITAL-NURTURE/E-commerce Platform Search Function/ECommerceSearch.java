// ECommerceSearch.java
import java.util.Arrays;

public class ECommerceSearch {

    // Linear Search: Checks each item one by one
    public static Product linearSearch(Product[] products, int targetId) {
        int steps = 0;
        for (Product p : products) {
            steps++;
            if (p.getProductId() == targetId) {
                System.out.println("Linear Search found target in " + steps + " steps.");
                return p;
            }
        }
        System.out.println("Linear Search failed after " + steps + " steps.");
        return null;
    }

    // Binary Search: Repeatedly cuts the sorted array in half
    public static Product binarySearch(Product[] products, int targetId) {
        int left = 0;
        int right = products.length - 1;
        int steps = 0;

        while (left <= right) {
            steps++;
            int mid = left + (right - left) / 2;
            Product midProduct = products[mid];

            if (midProduct.getProductId() == targetId) {
                System.out.println("Binary Search found target in " + steps + " steps.");
                return midProduct;
            }

            if (midProduct.getProductId() < targetId) {
                left = mid + 1; // Target is in the right half
            } else {
                right = mid - 1; // Target is in the left half
            }
        }
        System.out.println("Binary Search failed after " + steps + " steps.");
        return null;
    }

    public static void main(String[] args) {
        // 1. Setup: Unsorted array for Linear Search
        Product[] unsortedCatalog = {
            new Product(502, "Wireless Mouse", "Electronics"),
            new Product(105, "Running Shoes", "Apparel"),
            new Product(899, "Coffee Maker", "Home Goods"),
            new Product(304, "Mechanical Keyboard", "Electronics"),
            new Product(712, "Yoga Mat", "Fitness")
        };

        // 2. Setup: Sorted array for Binary Search
        Product[] sortedCatalog = unsortedCatalog.clone();
        Arrays.sort(sortedCatalog); // Sorts based on the compareTo method

        int searchTarget = 899;

        System.out.println("--- Executing Linear Search (Unsorted Data) ---");
        Product result1 = linearSearch(unsortedCatalog, searchTarget);
        System.out.println("Result: " + result1 + "\n");

        System.out.println("--- Executing Binary Search (Sorted Data) ---");
        Product result2 = binarySearch(sortedCatalog, searchTarget);
        System.out.println("Result: " + result2);
    }
}
