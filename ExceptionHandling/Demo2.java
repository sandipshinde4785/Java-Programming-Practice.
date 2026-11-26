public class Demo2 {
    public static void main(String[] args) {

        String value = "abc";

        try {
            int number = Integer.parseInt(value);
            System.out.println(number);
        }
        catch (NumberFormatException e) {
            System.out.println("Invalid number");
        }
        catch (NullPointerException e) {
            System.out.println("Value is null");
        }
    }
}