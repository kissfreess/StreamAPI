import java.util.stream.LongStream;

public class Task25 {
    public static void main(String[] args) {
        int number = 5;
        long factorial = LongStream.rangeClosed(1, number).reduce(1, (x, y) -> x * y);
        System.out.println(factorial);
    }
}
