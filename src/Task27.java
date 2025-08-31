import java.util.Comparator;
import java.util.List;

public class Task27 {
    public static void main(String[] args) {

        Product iphone15 = new Product("iPhone 15", 3000, "Electronics");
        Product iphone13 = new Product("iPhone 13", 1800, "Electronics");
        Product bookJava = new Product("Java", 50, "Books");
        Product bookVoinaiMir = new Product("Voina i Mir", 80, "Books");
        Product coffee = new Product("Coffee", 5, "Food");
        Product pizza = new Product("Pizza", 20, "Food");

        List<Product> products = List.of(iphone15, iphone13, bookJava, bookVoinaiMir, coffee, pizza);
        List<Product> result = products.stream().sorted((Comparator.comparingDouble(Product::getPrice).reversed())).toList();
        System.out.println(result);
    }
}
