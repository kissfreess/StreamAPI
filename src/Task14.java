import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Task14 {
    public static void main(String[] args) {
        List<Integer> list = List.of(1,3,6,2,7,8,9,10);

        List<Integer> evenNumbers = list.stream().filter(x -> x % 2 == 0).toList();
        List<Integer> oddNumbers = list.stream().filter(x -> x % 2 != 0).toList();

        System.out.println(evenNumbers);
        System.out.println(oddNumbers);

    }
}
