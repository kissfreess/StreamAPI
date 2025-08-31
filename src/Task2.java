import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Task2 {
    public static void main(String[] args) {
        List<String> words = Arrays.asList("apple", "banana", "cherry");
        List<String> result = words.stream().map(String::toUpperCase).toList();
        System.out.println(result);
    }
}
