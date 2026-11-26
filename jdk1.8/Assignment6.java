import java.util.*;
import java.util.stream.*;

public class Assignment6 {
    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(50, 10, 40, 20, 30);

        List<Integer> result = numbers.stream()
                                      .sorted()
                                      .collect(Collectors.toList());

        System.out.println("Ascending Order: " + result);
        System.out.println("Original List: " + numbers);
    }
}