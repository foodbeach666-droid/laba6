public class ex9 {
    public static void swapPairsReverse(char[] arr) {
        if (arr == null || arr.length <= 1) {
            return;
        }
        for (int i = 0, j = arr.length - 1; i < j; i++, j--) {
            char temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }
    }
    public static void main(String[] args) {
        char[] arr1 = {'A', 'B', 'C', 'D', 'E', 'F'};
        System.out.print("До:  ");
        printArray(arr1);

        swapPairsReverse(arr1);
        System.out.print("После: ");
        printArray(arr1);

        System.out.println();
    }
    private static void printArray(char[] arr) {
        if (arr == null) {
            System.out.println("null");
            return;
        }
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
}
