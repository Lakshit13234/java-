
import java.util.*;
import java.util.stream.*;
import java.util.Comparator;
import java.util.Map.Entry;

class Product {
    String name;
    double price;
    String category;

    Product(String name, double price, String category) {
        this.name = name;
        this.price = price;
        this.category = category;
    }
}

public class PartC_ProductStreamOps {
    public static void main(String[] args) {
        List<Product> products = Arrays.asList(
            new Product("Laptop", 75000, "Electronics"),
            new Product("Phone", 50000, "Electronics"),
            new Product("Shoes", 4000, "Fashion"),
            new Product("T-shirt", 1000, "Fashion"),
            new Product("Mixer", 3000, "Home")
        );

        // Group by category
        Map<String, List<Product>> grouped = products.stream()
                .collect(Collectors.groupingBy(p -> p.category));

        System.out.println("Products Grouped by Category:");
        grouped.forEach((category, list) -> {
            System.out.println(category + " -> " + list.stream().map(p -> p.name).collect(Collectors.toList()));
        });

        // Most expensive product in each category
        System.out.println("\nMost Expensive Product in Each Category:");
        products.stream()
                .collect(Collectors.groupingBy(
                        p -> p.category,
                        Collectors.maxBy(Comparator.comparingDouble(p -> p.price))
                ))
                .forEach((category, prod) -> System.out.println(category + ": " + prod.get().name + " - ₹" + prod.get().price));

        // Average price of all products
        double avgPrice = products.stream()
                .collect(Collectors.averagingDouble(p -> p.price));
        System.out.println("\nAverage Price of All Products: ₹" + avgPrice);
    }
}
