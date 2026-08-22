public class checkingDivisibility {

    public static boolean checkDivisibility(int n) {
        int temp = n;
        int sum = 0;
        int product = 1;

        while (temp > 0) {
            int digit = temp % 10;
            sum = sum + digit;
            product = product * digit;
            temp = temp / 10;
        }

        int total = sum + product;
        return n % total == 0;
    }
    public static void main(String[] args) {
        int n = 99;
        boolean result = checkDivisibility(n);
        System.out.println("n = " + n + " -> " + result);
        System.out.println("n = 23 -> " + checkDivisibility(23));
    }
}