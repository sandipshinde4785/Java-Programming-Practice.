import java.util.*;

public class binarysearch {

    public static void main(String x[]) {

        Scanner xyz = new Scanner(System.in);

        int arr[] = new int[10];

        System.out.println("Enter values in array");

        // Input
        for (int i = 0; i < arr.length; i++) {
            arr[i] = xyz.nextInt();
        }

        // Sort the array
        Arrays.sort(arr);

        System.out.println("Sorted Array: " + Arrays.toString(arr));

        System.out.println("Enter search key");
        int skey = xyz.nextInt();

        int L = 0;
        int R = arr.length - 1;
        int index = -1;

        while (L <= R) {

            int mid = L + (R - L) / 2;

            if (arr[mid] == skey) {
                index = mid;
                break;
            }

            if (arr[mid] < skey) {
                L = mid + 1;
            } else {
                R = mid - 1;
            }
        }

        if (index != -1)
            System.out.println("Data found at index " + index);
        else
            System.out.println("Data not found");

        
    }
}