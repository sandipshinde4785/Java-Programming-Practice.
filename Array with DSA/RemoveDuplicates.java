/*Question 14: Write a java program to remove duplicated values from arrays.
Input : Array = {10, 20, 20, 30, 40, 40, 50}
Output : Unique elements = {10, 20, 30, 40, 50}
Explanation:
Traverse the array, check if element already exists before adding to result, thus avoiding duplicates.*/
import java.util.Scanner;

class RemoveDuplicates {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        
       System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
      }

        int[] unique = new int[n]; 
        int k = 0; 

     
        for (int i = 0; i < n; i++) {
            boolean isDuplicate = false;

           
            for (int j = 0; j < k; j++) {
               if (arr[i] == unique[j]) {
                    isDuplicate = true;
                    break;
              }
          }

            
            if (!isDuplicate) {
                unique[k] = arr[i];
                k++;
            }
        }

        System.out.print("Unique elements = {");
        for (int i = 0; i < k; i++) {
            System.out.print(unique[i]);
            if (i < k - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("}");

        
    }
}