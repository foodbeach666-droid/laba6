public class ex5 {
    public static long sumOfSquares(int n) {
            if (n < 1) {
                return 0;
            }
            return n * (n + 1) * (2 * n + 1) / 6;
        }
        public static void main(String[] args) {
            System.out.println("1²   = " + sumOfSquares(1));
            System.out.println("2²+1² = " + sumOfSquares(2));
            System.out.println("До 5  = " + sumOfSquares(5));
            System.out.println("До 10 = " + sumOfSquares(10));
            System.out.println("До 20 = " + sumOfSquares(20));
        }
    }

