import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class Task12 {
    public static void main(String[] args) {
        List<String> strings = List.of("one", "two", "two", "three", "four", "four");

        List<String> sorted = strings.stream().distinct().sorted().toList();
        System.out.println(sorted);
    }
}
