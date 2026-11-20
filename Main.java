import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите первое число");
        int a = sc.nextInt();
        System.out.println("Введите второе число");
        int b = sc.nextInt();

        System.out.println("Через сдвиги и сложение: " + sdwig(a, b));
        System.out.println("Через рекурсивное удвоение: " + recoursedouble(a, b));
        System.out.println("Через квадраты: " + squares(a, b));
        System.out.println("Через логарифмы: " + logarifms(a, b));
        System.out.println("Через строки: " + stringRepeat(a, b));
    }

    public static int sdwig(int a, int b) {
        int result = 0;
        int x = Math.abs(a);
        int y = Math.abs(b);
        while (y > 0) {
            if ((y & 1) == 1) {
                result += x;
            }
            x = x << 1;
            y = y >> 1;
        }
        if ((a < 0 && b > 0) || (a > 0 && b < 0)) {
            return -result;
        }
        return result;
    }

    public static int recoursedouble(int a, int b) {
        if (b == 0) {
            return 0;
        }
        if (b < 0) {
            return -recoursedouble(a, -b);
        }
        int half = recoursedouble(a, b >> 1);
        if (b % 2 == 0) {
            return half + half;
        }
        return half + half + a;
    }

    public static int squares(int a, int b) {
        return (square(a + b) - square(a - b)) >> 2;
    }

    public static int square(int n) {
        n = Math.abs(n);
        if (n == 0) {
            return 0;
        }
        int h = n >> 1;
        int result = square(h) << 2;
        if (n % 2 == 0) {
            return result;
        }
        return result + (h << 2) + 1;
    }
    public static int logarifms(int a, int b) {
        if (a == 0 || b == 0) {
            return 0;
        }
        double sum = Math.log(Math.abs(a)) + Math.log(Math.abs(b));
        int result = (int) Math.round(Math.exp(sum));

        if ((a < 0 && b > 0) || (a > 0 && b < 0)) {
            return -result;
        }
        return result;
    }

    public static int stringRepeat(int a, int b) {
        int result = "x".repeat(Math.abs(a)).repeat(Math.abs(b)).length();

        if ((a < 0 && b > 0) || (a > 0 && b < 0)) {
            return -result;
        }
        return result;
    }
}