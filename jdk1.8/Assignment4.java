import java.util.*;
import java.util.stream.*;

public class Assignment4 {
    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(
            25, 45, 120, 150, 80, 200
        );

        Optional<Integer> result = numbers.stream()
                                          .filter(n -> n > 100)
                                          .findFirst();

        System.out.println("First Number Greater Than 100: "
                           + result.orElse(null));
    }
}