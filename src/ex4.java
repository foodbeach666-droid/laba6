public class ex4 {
        public static long doubleFactorial(int n) {
            if (n < 0) {
                throw new IllegalArgumentException("Отрицательное число: " + n);
            }
            if (n == 0 || n == 1) {
                return 1;
            }
            long result = 1;
            int current = n;

            while (current > 0) {
                result *= current;
                current -= 2;
            }
            return result;
        }
        public static long doubleFactorialRecursive(int n) {
            if (n < 0) {
                throw new IllegalArgumentException("Отрицательное число");
            }
            if (n == 0 || n == 1) {
                return 1;
            }
            return n * doubleFactorialRecursive(n - 2);
        }
        public static long doubleFactorialOptimized(int n) {
            if (n < 0) {
                throw new IllegalArgumentException("Отрицательное число");
            }
            if (n == 0 || n == 1) return 1;

            long result = 1;

            if (n % 2 == 0) {
                for (int i = 2; i <= n; i += 2) {
                    result *= i;
                }
            } else {
                for (int i = 1; i <= n; i += 2) {
                    result *= i;
                }
            }
            return result;
        }
        public static void main(String[] args) {
            int[] tests = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 20};
            System.out.println(" n     n!!          (циклический способ)");
            System.out.println("-------------------------------------");
            for (int n : tests) {
                System.out.printf("%2d   %12d%n", n, doubleFactorial(n));
            }
            System.out.println("\nПроверка больших значений:");
            System.out.println("15!! = " + doubleFactorial(15));
            System.out.println("20!! = " + doubleFactorial(20));
        }
    }

