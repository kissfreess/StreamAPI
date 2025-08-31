import java.util.List;

public class Task5 {
    public static void main(String[] args) {
        List<Integer> list = List.of(1,3,6,2,7,8,9,10);
        boolean isPositive = list.stream().allMatch(x -> x > 0);
        System.out.println(isPositive);
    }
}
