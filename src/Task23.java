import java.util.List;

public class Task23 {
    public static void main(String[] args) {
        List<Integer> list = List.of(1,2,3,4);
        Integer max = list.stream().max(Integer::compareTo).get();
        Integer min = list.stream().min(Integer::compareTo).get();
        System.out.println(max);
        System.out.println(min);
    }
}
