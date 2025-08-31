import java.util.List;

public class Task21 {
    public static void main(String[] args) {
        List<Integer> list = List.of(1,2,3,4);
        int sum = list.stream().mapToInt(x -> x * x).sum();
        System.out.println(sum);
    }
}
