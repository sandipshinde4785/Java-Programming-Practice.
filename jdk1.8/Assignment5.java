import java.util.*;
import java.util.stream.*;

public class Assignment5 {
    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(
            10, 20, 30, 20, 40, 10, 50, 30, 60
        );

        List<Integer> duplicates = numbers.stream()
                .filter(n -> Collections.frequency(numbers, n) > 1)
                .distinct()
                .collect(Collectors.toList());

        System.out.println("Duplicate Elements: " + duplicates);
    }
}