import java.util.List;

public class Task28 {
    public static void main(String[] args) {
        List<Integer> list = List.of(1,2,3,4,5,6,7,8,9);
        int sum = list.stream().filter(x -> x % 2 == 0).mapToInt(x -> x * x).sum();
        System.out.println(sum);
    }
}
