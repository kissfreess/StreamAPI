import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class Task26 {
    public static void main(String[] args) {
//                          решал с ГПТ!!!!!!!!!!!!!!!!!!!!!!!!!!!!

        Product iphone15 = new Product("iPhone 15", 3000, "Electronics");
        Product iphone13 = new Product("iPhone 13", 1800, "Electronics");
        Product bookJava = new Product("Java", 50, "Books");
        Product bookVoinaiMir = new Product("Voina i Mir", 80, "Books");
        Product coffee = new Product("Coffee", 5, "Food");
        Product pizza = new Product("Pizza", 20, "Food");

        List<Product> products = List.of(iphone15, iphone13, bookJava, bookVoinaiMir, coffee, pizza);
        Map<String, Optional<Product>> map = products.stream().collect(Collectors.groupingBy(Product::getCategory,
                Collectors.reducing((x, y) -> x.getPrice() > y.getPrice() ? x : y)));

        Map<String, Product> result = map.entrySet().stream().filter(entry -> entry.getValue().isPresent())
                .collect(Collectors.toMap(Map.Entry::getKey, entry -> entry.getValue().get()));


        System.out.println(result);
    }
}
    class Product{
        private String name;
        private double price;
        private String category;

        public Product(String name, double price, String category) {
            this.name = name;
            this.price = price;
            this.category = category;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public double getPrice() {
            return price;
        }

        public void setPrice(double price) {
            this.price = price;
        }

        public String getCategory() {
            return category;
        }

        public void setCategory(String category) {
            this.category = category;
        }

        @Override
        public String toString() {
            return "Product{" +
                    "name='" + name + '\'' +
                    ", price=" + price +
                    ", category='" + category + '\'' +
                    '}';
        }
    }


