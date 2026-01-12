public class ex3 {
    public static int max(int... numbers) {
        if (numbers == null || numbers.length == 0) {
            throw new IllegalArgumentException("Не переданы числа");
        }
        int maximum = numbers[0];
        for (int num : numbers) {
            if (num > maximum) {
                maximum = num;
            }
        }
        return maximum;
    }
    public static int min(int... numbers) {
        if (numbers == null || numbers.length == 0) {
            throw new IllegalArgumentException("Не переданы числа");
        }
        int minimum = numbers[0];
        for (int num : numbers) {
            if (num < minimum) {
                minimum = num;
            }
        }
        return minimum;
    }
    public static double average(int... numbers) {
        if (numbers == null || numbers.length == 0) {
            throw new IllegalArgumentException("Не переданы числа");
        }
        long sum = 0;
        for (int num : numbers) {
            sum += num;
        }
        return (double) sum / numbers.length;
    }
    public static int MAX(int[] numbers) {
        if (numbers == null || numbers.length == 0) {
            throw new IllegalArgumentException("Массив пуст или null");
        }
        int maximum = numbers[0];
        for (int num : numbers) {
            if (num > maximum) maximum = num;
        }
        return maximum;
    }
    public static int MIN(int[] numbers) {
        if (numbers == null || numbers.length == 0) {
            throw new IllegalArgumentException("Массив пуст или null");
        }
        int minimum = numbers[0];
        for (int num : numbers) {
            if (num < minimum) minimum = num;
        }
        return minimum;
    }
    public static double Average(int[] numbers) {
        if (numbers == null || numbers.length == 0) {
            throw new IllegalArgumentException("Массив пуст или null");
        }
        long sum = 0;
        for (int num : numbers) {
            sum += num;
        }
        return (double) sum / numbers.length;
    }
    public static void main(String[] args) {
        System.out.println("max(3, 8, -5, 12, 0)     = " + max(3, 8, -5, 12, 0));
        System.out.println("min(3, 8, -5, 12, 0)     = " + min(3, 8, -5, 12, 0));
        System.out.println("average(3, 8, -5, 12, 0) = " + average(3, 8, -5, 12, 0));

        System.out.println();

        int[] data = {7, 2, 9, -4, 11, 5};
        System.out.println("max из массива           = " + max(data));
        System.out.println("min из массива           = " + min(data));
        System.out.println("average из массива       = " + average(data));

        System.out.println();

        System.out.println("max(10)                  = " + max(10));
        System.out.println("average(1,2,3,4,5,6,7)   = " + average(1,2,3,4,5,6,7));
    }
}
