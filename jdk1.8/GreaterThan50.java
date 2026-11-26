
import java.util.*;
import java.util.stream.*;

public class GreaterThan50
{
    public static void main(String x[])
    {
      
        List<Integer> numbers = Arrays.asList(10, 55, 60, 25, 80, 45, 90, 30);     
        List<Integer> result = numbers.stream()
        .filter(n -> n > 50)
        .collect(Collectors.toList());      
        System.out.println("Original List: " + numbers);
        System.out.println("Numbers Greater Than 50: " + result);
    }
}
