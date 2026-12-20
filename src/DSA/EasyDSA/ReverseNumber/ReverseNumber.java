package DSA.EasyDSA.ReverseNumber;

public class ReverseNumber {

    static int reverse(int n) {
        // TODO: write logic

        long reversed = 0;

        while (n != 0) {
            int lastDigit = n % 10;
            reversed = reversed * 10 + lastDigit;
            n = n / 10;
        }

        // Return 0 if the answer is too big for an int
        if (reversed > Integer.MAX_VALUE || reversed < Integer.MIN_VALUE) {
            return 0;
        }

        return (int) reversed;
    }

    public static void main(String[] args) {
        int n = 12345;
        System.out.println("Reverse of " + n + " = " + reverse(n));
    }
}
