import java.util.List;
import java.util.stream.Collectors;

public class Task30 {
    public static void main(String[] args) {
        List<String> list = List.of("one", "two", "three", "IntelliJ IDEA", "JetBrains");
        String result = list.stream().filter(x -> x.length() > 3).map(String::toUpperCase).sorted().collect(Collectors.joining(" | "));
        System.out.println(result);
    }
}
