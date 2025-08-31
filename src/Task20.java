import java.util.List;

public class Task20 {
    public static void main(String[] args) {
        List<String> list = List.of("one", "two", "three", "IntelliJ IDEA", "JetBrains");
        List<String> firstLetters = list.stream().map(x -> x.substring(0,1)).toList();
        System.out.println(firstLetters);
    }
}
