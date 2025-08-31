import java.util.IntSummaryStatistics;
import java.util.List;

public class Task24 {
    public static void main(String[] args) {
        List<Integer> list = List.of(10,20,30,40);
        IntSummaryStatistics statistic = list.stream().mapToInt(Integer::intValue).summaryStatistics();
        System.out.println("max = " + statistic.getMax());
        System.out.println("average = " + statistic.getAverage());
        System.out.println("count = " + statistic.getCount());
        System.out.println("min = " + statistic.getMin());
        System.out.println("sum = " + statistic.getSum());

    }
}
