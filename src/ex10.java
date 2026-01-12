public class ex10 {
    public static int[] getMinMax(int... numbers) {
        if (numbers == null || numbers.length == 0) {
            throw new IllegalArgumentException("Не переданы числа");
        }
        int min = numbers[0];
        int max = numbers[0];

        for (int num : numbers) {
            if (num < min) min = num;
            if (num > max) max = num;
        }
        return new int[]{min, max};
    }
    public static void main(String[] args) {
        int[] data = {10, -5, 8, 12, 3};
        int[] result = getMinMax(data);
        System.out.println("min: " + result[0] + ", max: " + result[1]);
    }
}
