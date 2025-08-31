import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Stream;

public class Task11 {
    public static void main(String[] args) {
        List<Integer> list1 = List.of(1,2,3,4);
        List<Integer> list2 = List.of(5,6,7,8);

        List<List<Integer>> lists = List.of(list1, list2);
        List<Integer> result = lists.stream().flatMap(Collection::stream).toList();
        System.out.println(result);

    }
}
