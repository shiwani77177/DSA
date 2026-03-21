import java.util.Scanner;

public class backtrackNumber {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter the value of n: ");
            int n = sc.nextInt();
            backNum(n);
        }
    }

    static void backNum(int i) {
        if (i < 1) {
            return;
        }
        System.out.println(i);
        backNum(i - 1);
    }
}

