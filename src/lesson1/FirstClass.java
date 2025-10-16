package lesson1;

public class FirstClass {
    public static void main(String[] args) {

        // вывод на экран

        System.out.println("АМОГУС");
        System.out.println("Пивет");

        // тип данных Integer - целое число (-2 147 483 648 - 2 127 483 648)
        // тип данных Byte (-128 - 127)
        // тип данных Short (-32768 - 32767)
        // тип данных Long
        // целое число

        int a =20;
        int b =7;
        System.out.println(a / b);
        System.out.println(a % b);

        // числа с плавающей точкой - тип данных Float И Double
        // float (32бит = 4 айта)
        // double (64 бит = 8 байт)

        double c = 0.4;
        double f = 0.9;
        System.out.println(c + f);

        // логический тип данных
        // boolean (32 бит) - true, false

        int d = 55;
        int t = 55;
        System.out.println(d >= t);
        System.out.println(d == t); //равенство
        System.out.println(d != t); //неравенство

        // Константы
        // отличие от переменных константам можно присвоить значение 1 раз
        // в JAVA константы всегда КАПСОМ
        final int LIMIT = 5;

        // Символьный тип char (один символ)
        // char - одинарные ковычки String - двойные
        // \n - перевод строки
        // \t - табуляция
        System.out.println('\n');
        System.out.println("hello");
        System.out.print('\u2691');
        System.out.println('\u260E');
    }
}

