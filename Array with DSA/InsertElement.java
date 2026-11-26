/*Question 12: Write a program in java to insert an element at desired position from an array.
Input the size of array : 6

Input 5 elements in the array in ascending order :
1 2 3 4 5

Input the position where to insert : 2
Value : 200

Expected Output : The new list is : 1 2 200 3 4 5*/

import java.util.Scanner;

class InsertElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        System.out.print("Input the size of array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        
        System.out.println("Input " + (n - 1) + " elements in the array:");
        for (int i = 0; i < n - 1; i++) {
            arr[i] = sc.nextInt();
        }
       
        System.out.print("Input the position where to insert: ");
        int pos = sc.nextInt();

        System.out.print("Value: ");
        int value = sc.nextInt();

       
        for (int i = n - 1; i >= pos; i--) {
            arr[i] = arr[i - 1];
        }

        arr[pos - 1] = value;

      
        System.out.print("The new list is: ");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        
    }
}