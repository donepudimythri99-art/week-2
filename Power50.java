import java.util.Scanner;
public class Power50 {
    public static int myPow(int x, int n) {
        if (n == 0) {
            return 1;
        }
        if (n < 0) {
            return 1/ myPow(x, n + 1);
        }
        return x * myPow(x, n - 1);
    }

    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter the value of x:");
    int x = sc.nextInt();
    System.out.print("Enter the value of n:");
    int n = sc.nextInt();
        System.out.println(myPow(x, n));
    }
}