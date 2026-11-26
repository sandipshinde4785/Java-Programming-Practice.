import java.util.*;

public class Divapplication {
    static int arr[];

    public static void main(String x[]) {

        try {
            arr[0] = arr[0] - 1000;
            System.out.println(arr[0]);
        }
        catch (NullPointerException ex) {
            System.out.println("Error is " + ex.getMessage());
        }
    }
}