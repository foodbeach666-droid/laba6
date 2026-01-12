public class ex1 {
    private char charField;
        private String textField;
        public ex1() {
            this.charField = '\0';
            this.textField = "";
        }
        public void setValue(char c) {
            this.charField = c;
            System.out.println("Присвоено символьному полю: " + c);
        }
        public void setValue(String text) {
            this.textField = text;
            System.out.println("Присвоено текстовому полю: " + text);
        }
        public void setValue(char[] charArray) {
            if (charArray.length == 1) {
                this.charField = charArray[0];
                System.out.println("Присвоено символьному полю из массива: " + charArray[0]);
            } else {
                this.textField = new String(charArray);
                System.out.println("Присвоено текстовому полю из массива: " + this.textField);
            }
        }
        public char getCharField() {
            return charField;
        }
        public String getTextField() {
            return textField;
        }
        public void displayFields() {
            System.out.println("--- Текущие значения полей ---");
            System.out.println("Символьное поле: " + charField);
            System.out.println("Текстовое поле: " + textField);
            System.out.println("-------------------------------");
        }
        public static void main(String[] args) {
            ex1 handler = new ex1();

            System.out.println("=== Демонстрация работы программы ===");
            handler.setValue('A');
            handler.displayFields();

            handler.setValue("Привет, мир!");
            handler.displayFields();

            char[] singleChar = {'Z'};
            handler.setValue(singleChar);
            handler.displayFields();

            char[] multipleChars = {'J', 'a', 'v', 'a'};
            handler.setValue(multipleChars);
            handler.displayFields();

            char[] anotherArray = {'Т', 'е', 'с', 't'};
            handler.setValue(anotherArray);
            handler.displayFields();
        }
    }
