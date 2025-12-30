import java.util.*;
import java.util.stream.Collectors;

public class qn20 {
    public static void main(String[] args) {
        var list = new ArrayList<Integer>();
        for (int i = 2; i <= 20; i += 2) {
            list.add(i);
        }
        IntSummaryStatistics stat = list.stream()
                                                .collect(Collectors.summarizingInt(x -> x));

        System.out.println(stat.getAverage() + "\n" +
                           stat.getSum() + "\n" +
                           stat.getMax() + "\n" +
                           stat.getMin());
    }
}
