import java.util.*;

public class Linearsearch {

    public static void main(String x[]) {

        // Create Scanner object to take input
        Scanner xyz = new Scanner(System.in);

        // Create an array of size 10
        int arr[] = new int[10];

        // Read array elements from the user
        System.out.println("Enter values in array");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = xyz.nextInt();
        }

        // Read the search key
        System.out.println("Enter search key");
        int skey = xyz.nextInt();

        // Assume the element is not found
        int index = -1;

        // Perform Linear Search
        for (int i = 0; i < arr.length; i++) {

            // Compare each element with the search key
            if (arr[i] == skey) {
                index = i; // Store the index
                break;     // Stop searching
            }
        }

        // Display the result
        if (index != -1) {
            System.out.println("Data found at index " + index);
        } else {
            System.out.println("Data not found");
        }

        xyz.close();
    }
}