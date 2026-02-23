import java.util.*;

// Class Product
class Product {
    String name;
    double price;

    Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String toString() {
        return name + " - " + price;
    }
}

public class Bai6 {
    public static void main(String[] args) {

        List<Product> list = new ArrayList<>();
        list.add(new Product("Laptop", 1500));
        list.add(new Product("Phone", 800));
        list.add(new Product("Tablet", 1000));

        Collections.sort(list, new Comparator<Product>() {
            public int compare(Product p1, Product p2) {
                return Double.compare(p1.price, p2.price);
            }
        });

        // Lambda
        Collections.sort(list, (p1, p2) -> p1.name.compareTo(p2.name));

        list.forEach(System.out::println);
    }
}