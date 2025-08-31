import java.util.Comparator;
import java.util.List;

public class Task17 {
    public static void main(String[] args) {
        List<String> list = List.of("one", "two", "three");
        String max = list.stream().max(Comparator.comparingInt(String::length)).get();
        System.out.println(max);
    }
}
