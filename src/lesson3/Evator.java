package lesson3;

public class Evator {
    public static void main(String[] args) {
        //70 этажный неюоскрёб
        // просторная 5-уровняя парковка
        int floor;
        for (floor = -5; floor <= 70; floor++) {
            if (floor == 0) {
                continue;
            }
            System.out.println("Этаж " + floor);
        }
    }
}
// Ярик бабизьяна