class Solution {
    public static void main (String x[]) {
        int temp = x;
        int sum = 0;

        // Find sum of digits
        while (temp > 0) {
            int digit = temp % 10;
            sum = sum + digit;
            temp = temp / 10;
        }

        // Check Harshad number
        if (x % sum == 0) {
            return sum;
        } else {
            return -1;
        }
    }
}