import java.util.List;

public class Task22 {
    public static void main(String[] args) {
        List<Integer> list = List.of(1,2,3,4);
        Integer result = list.stream().reduce(1, (x, y) -> x * y);
        System.out.println(result);
    }
}
