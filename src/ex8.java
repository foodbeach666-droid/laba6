public class ex8 {
    public static double getAverage(int[] arr) {
        if (arr == null || arr.length == 0) {
            return 0.0;
        }
        long sum = 0;
        for (int number : arr) {
            sum += number;
        }
        return (double) sum / arr.length;
    }
    public static void main(String[] args) {
        int[] a1 = {5, 8, 3, 12, 7};
        System.out.println("Среднее: " + getAverage(a1));
    }
}
