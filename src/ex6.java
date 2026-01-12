import java.util.Arrays;
public class ex6 {
    public static int[] getFirstElements(int[] array, int count) {
        if (count >= array.length) {
            return Arrays.copyOf(array, array.length);
        }
        return Arrays.copyOf(array, count);
    }
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};

        System.out.println("Исходный массив: " + Arrays.toString(arr));
        System.out.println("Первые 3: " + Arrays.toString(getFirstElements(arr, 3)));
        System.out.println("Первые 6: " + Arrays.toString(getFirstElements(arr, 6)));
        System.out.println("Первые 5: " + Arrays.toString(getFirstElements(arr, 5)));
    }
}
