import java.util.Scanner;

class StrongNumber32 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();

        int count = 0;
        int num = 1;

        while (count < n) {
            int temp = num;
            int sum = 0;

            // Calculate sum of factorial of digits
            while (temp > 0) {
                int digit = temp % 10;

                int fact = 1;
                for (int i = 1; i <= digit; i++) {
                    fact = fact * i;
                }

                sum = sum + fact;
                temp = temp / 10;
            }

            // Check Strong Number
            if (sum == num) {
                System.out.print(num + " ");
                count++;
            }

            num++;
        }
    }
}