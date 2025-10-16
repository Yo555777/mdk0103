package lesson3;

public class Lesson_For {
    public static void main(String[] args) {
        // цикл for
        // for (инцилизация; сдлвте; счетчик (изменение))
        // ИНИЦИЛИЗАЦИЯ - СОЗДАНИЕ ПЕРЕМЕННОЙ СЧЁТЧИКА
        // условие - проверка перед каждой итерацией
        // ( если истинно - тело цикла выполняет, если ложно - цикл заканчивается
        // изменение - оператор, который срабатывает после каждой итерации.
        // обычно уведичивается или уменьшаетсяч
        for (int i = 0; i < 10; i++) {
            System.out.println("Привет");
        }


        int i = 0;
        while (i < 0) {
            System.out.println("привет!");
            i++;
        }
        // несколько переменный в цикле
        for (int left = 1, right = 10; left <= 10; left++, right--) {
            System.out.println(left + " " + right);
        }
    }
}
