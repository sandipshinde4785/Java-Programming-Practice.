/*Question 15: Write a java program to find common elements between two arrays.
Input :
Array1 = {1, 2, 3, 4, 5}
Array2 = {3, 4, 5, 6, 7}
Output : Common elements = {3, 4, 5}
Explanation :
Compare each element of Array1 with all elements of Array2, if match found ? it is a common element.

Asked In Companies:*/
import java.util.Scanner;

class CommonElements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        System.out.print("Enter size of Array1: ");
        int n1 = sc.nextInt();
        int[] arr1 = new int[n1];

        System.out.println("Enter elements of Array1:");
        for (int i = 0; i < n1; i++) {
            arr1[i] = sc.nextInt();
        }

      
        System.out.print("Enter size of Array2: ");
        int n2 = sc.nextInt();
        int[] arr2 = new int[n2];

        System.out.println("Enter elements of Array2:");
        for (int i = 0; i < n2; i++) {
            arr2[i] = sc.nextInt();
        }

        System.out.print("Common elements = {");
        boolean foundAny = false;

       
        for (int i = 0; i < n1; i++) {
            for (int j = 0; j < n2; j++) {
                if (arr1[i] == arr2[j]) {
                   
                    boolean alreadyPrinted = false;
                    for (int k = 0; k < i; k++) {
                        if (arr1[k] == arr1[i]) {
                            alreadyPrinted = true;
                            break;
                        }
                    }

                    if (!alreadyPrinted) {
                        if (foundAny) {
                            System.out.print(", ");
                        }
                        System.out.print(arr1[i]);
                        foundAny = true;
                    }
                    break;
                }
            }
        }

        System.out.println("}");

       
    }
}