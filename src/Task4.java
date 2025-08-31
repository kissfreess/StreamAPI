import java.util.List;
import java.util.Optional;

public class Task4 {
    public static void main(String[] args) {
        List<Integer> list = List.of(1,3,6,2,7,8,9,10);
        Optional<Integer> result = list.stream().filter(x -> x > 3).findFirst();
        result.ifPresent(System.out::println);
    }
}
