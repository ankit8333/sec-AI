public class isodd {
    // Function to check if a number is odd
    public static boolean isOdd(int number) {
        return number % 2 != 0;
    }

    public static void main(String[] args) {
        int num = 7;
        if (isOdd(num)) {
            System.out.println(num + " is odd");
        } else {
            System.out.println(num + " is even");
        }
    }
}
