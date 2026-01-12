public class ex7 {
    public static int[] getCharCodes(char[] chars) {
        if (chars == null) {
            return new int[0];
        }
        int[] codes = new int[chars.length];
        for (int i = 0; i < chars.length; i++) {
            codes[i] = chars[i];
        }
        return codes;
    }
    public static void main(String[] args) {
        char[] text = {'П', 'р', 'и', 'в', 'е', 'т', ' ', 'м', 'и', 'р', '!'};
        int[] codes = getCharCodes(text);
        System.out.print("Символы: ");
        for (char c : text) {
            System.out.print(c);
        }
        System.out.println();
        System.out.print("Коды: ");
        for (int code : codes) {
            System.out.print(code + " ");
        }
        System.out.println();
    }
}
