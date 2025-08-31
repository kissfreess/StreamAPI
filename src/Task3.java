import java.util.List;

public class Task3 {
    public static void main(String[] args) {
        List<Integer> list = List.of(1,2,3,4,5,6,7,8,9,10);
        long count = list.stream().filter(x -> x > 5).count();
        System.out.println(count);

    }
}
