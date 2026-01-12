public class ex2 {
    private static int count = 0;
    public static void showAndIncrement() {
        System.out.println("Текущее значение статического поля: " + count);
        count++;
    }
    public static int getCurrentValue() {
        return count;
    }
    public static void reset() {
        count = 0;
        System.out.println("Счетчик сброшен");
    }
    public static void main(String[] args) {
        System.out.println("=== Демонстрация работы статического счетчика ===");

        System.out.println("Первый вызов:");
        ex2.showAndIncrement();

        System.out.println("Второй вызов:");
        ex2.showAndIncrement();

        System.out.println("Третий вызов:");
        ex2.showAndIncrement();

        System.out.println("Четвертый вызов:");
        ex2.showAndIncrement();

        System.out.println("Пятый вызов:");
        ex2.showAndIncrement();

        System.out.println("--- Создание объектов класса ---");
        ex2 obj1 = new ex2();
        ex2 obj2 = new ex2();

        System.out.println("Вызов через первый объект:");
        obj1.showAndIncrement();

        System.out.println("Вызов через второй объект:");
        obj2.showAndIncrement();

        System.out.println("Вызов через класс:");
        ex2.showAndIncrement();

        System.out.println();
        ex2.reset();

        System.out.println("После сброса:");
        ex2.showAndIncrement();
        ex2.showAndIncrement();
    }
}

