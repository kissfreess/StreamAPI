import java.util.List;
import java.util.stream.Collectors;

public class Task16 {
    public static void main(String[] args) {
        List<String> list = List.of("one", "two", "three");
        String result = String.join(",", list);
        System.out.println(result);
    }
}
