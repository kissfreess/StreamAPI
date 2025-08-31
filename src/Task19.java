import java.util.List;

public class Task19 {
    public static void main(String[] args) {
        List<String> list = List.of("one", "two", "three", "IntelliJ IDEA", "JetBrains");
        List<String> lengthMore5 = list.stream().filter(s -> s.length() > 5).toList();
        System.out.println(lengthMore5);
    }
}
