import java.util.*;

public class Assignment3 {
    public static void main(String[] args) {

        List<String> employees = Arrays.asList(
            "Amit", "Rahul", "Sneha", "Priya", "Vikas"
        );

        boolean result = employees.stream()
                                  .anyMatch(name -> name.equals("Rahul"));

        System.out.println("Employee Rahul Found: " + result);
    }
}