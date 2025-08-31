import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Task18 {
    public static void main(String[] args) {
        List<String> list = List.of("one", "two", "three");
        Map<String, Integer> countSymbols = list.stream().collect(Collectors.toMap(x -> x, String::length));
        System.out.println(countSymbols);
    }
}
