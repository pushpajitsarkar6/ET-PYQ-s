import java.util.stream.Stream;

public class qn17 {
    public static void main(String[] args) {
        Stream.iterate(1, n -> n * 2)
              .map(n -> n + 1)
              .filter(n -> n % 3 == 0)
              .limit(3)
              .forEach(x -> System.out.print(x + " "));
    }
}
