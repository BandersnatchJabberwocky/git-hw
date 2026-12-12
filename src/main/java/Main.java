package main.java;

public class Main {
    public static void main(String[] args) {
        task14();
        task15();
    }

    public static void task14() {
        // 1. Проверить, является ли число чётным
        int number1 = 7;
        if (number1 % 2 == 0) {
            System.out.println(number1 + " - чётное число");
        } else {
            System.out.println(number1 + " - нечётное число");
        }

        // 2. Найти максимум из двух чисел
        int a = 15, b = 23;
        int max = Math.max(a, b);
        System.out.println(max + " - максимальное число");

        // 3. Определить знак числа
        int number3 = -5;
        if (number3 > 0) {
            System.out.println(number3 + " - положительное число");
        } else if (number3 < 0) {
            System.out.println(number3 + " - отрицательное число");
        } else {
            System.out.println(number3 + " - ноль");
        }

        // 4. Вывести, високосный год или нет
        int year = 2024;
        boolean isLeap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
        if (isLeap) {
            System.out.println(year + " - високосный год");
        } else {
            System.out.println(year + " - не високосный год");
        }

        System.out.println();
    }

    public static void task15() {
        // 1. Объявить все 8 примитивных типов и вывести их значения
        byte    b = 127;          // 1 байт,  -128..127
        short   s = 32000;        // 2 байта, -32768..32767
        int     i = 2_000_000;    // 4 байта
        long    l = 9_000_000_000L; // 8 байт
        float   f = 3.14f;        // 4 байта
        double  d = 3.1415926535; // 8 байт
        char    c = 'A';          // 2 байта
        boolean flag = true;      // true / false

        System.out.println("byte    = " + b);
        System.out.println("short   = " + s);
        System.out.println("int     = " + i);
        System.out.println("long    = " + l);
        System.out.println("float   = " + f);
        System.out.println("double  = " + d);
        System.out.println("char    = " + c);
        System.out.println("boolean = " + flag);

        // 2. Создать константу для числа π и посчитать площадь круга
        final double PI = 3.141592653589793;
        // Входные данные
        double radius = 7.5;
        // Расчёт
        double area = PI * radius * radius;

        System.out.printf("Радиус: %f%n", radius);
        System.out.printf("Площадь круга: %f%n", area);

        // 3. Подсчитать стоимость с использованием констант
        final double PRICE_PER_KG      = 250.50;
        final double DISCOUNT          = 0.10;
        final int    MIN_KG_FOR_DISCOUNT = 10;
        // Входные данные
        double kg = 12;
        // Расчёт
        double total = kg * PRICE_PER_KG;
        boolean hasDiscount = kg >= MIN_KG_FOR_DISCOUNT;
        if (hasDiscount) {
            total = total * (1 - DISCOUNT);
        }

        System.out.printf("Итого к оплате: %f%n", total);

        System.out.println();
    }
}