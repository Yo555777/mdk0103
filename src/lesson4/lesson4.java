package lesson4;

public class lesson4 {
    public static void main(String[] args) {
        /*
        дробные числа
        -float - точность (примерно 7 знаков после запятой
        -double - точность (примерно 15-16 знаков после запятой1) - 8 байт
         */
        double pi = 3.1415926;
        double x = 0.1 + 0.2; // 0.3
        System.out.println(x);

        // автоматическое и явное преобразование
        int i = 2;
        double d = i;
        System.out.println(d);

        double dd = 3.7;
        int ii = (int) dd; // Явное преобразование
        System.out.println(ii);

        double temp = 25.5366445363;
        System.out.println(temp);
        System.out.println(String.format("%.2f", temp));
        System.out.printf("%.3f", temp);
        System.out.println();


        // Ошибки с вещественными числам
        float f = 1.23f; // с loat всегда добавляем суффикс f

        int a = 7, b = 2; // деление 2 int - результат будет int
        double result = (double) a / b; // 3.5
        System.out.println(result);

        System.out.println(x == 0.3);
        double res = 0;
        for(int i1 = 0; i1 < 10; i1++) {
            res = res + 0.1;
        }
        System.out.println(res); //  0.9999999999999999
        System.out.println(Math.round(res));

        // math
        // окгругление до ближайшего числа
        System.out.println(Math.round(2.3)); // 2
        System.out.println(Math.round(2.5)); // 3

        // Math.floor(значение) - округляет в меньшую сторону
        System.out.println(Math.floor(2.5)); // 2

        // Math.ceil(значение) - округляет в больщую сторону
        System.out.println(Math.ceil(2.3)); // 3


    }
}
