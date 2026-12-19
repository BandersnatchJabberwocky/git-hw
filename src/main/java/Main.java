package main.java;

import java.util.Arrays;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        task14();
        task15();
        task17();
        task18();
        task19();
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

    public static void task17() {
        // 1. Найти первое число от 10, кратное 7, пропуская чётные
        int found = -1;
        for (int n = 10; n <= 1000; n++) {
            if (n % 2 == 0) continue;
            if (n % 7 == 0) { found = n; break; }
        }
        System.out.println("Первое нечётное число от 10, кратное 7: " + found);

        // 2. Заполнить массив из 10 случайных чисел 1..100
        Random rand = new Random();
        int[] arr = new int[10];
        for (int i = 0; i < arr.length; i++) arr[i] = rand.nextInt(100) + 1;
        // Вывести массив
        System.out.println("Исходный массив: " + Arrays.toString(arr));

        // Найти сумму, среднее, максимум, минимум. Посчитать количество чётных и нечётных
        int sum = 0, max = arr[0], min = arr[0], even = 0, odd = 0;
        for (int x : arr) {
            sum += x;
            if (x > max) max = x;
            if (x < min) min = x;
            if (x % 2 == 0) even++; else odd++;
        }
        double avg = (double) sum / arr.length;

        System.out.println("Сумма:      " + sum);
        System.out.println ("Среднее:   " + avg);
        System.out.println("Максимум:   " + max);
        System.out.println("Минимум:    " + min);
        System.out.println("Чётных:     " + even + ", Нечётных: " + odd);

        // Развернуть массив и вывести его.
        int[] reversed = new int[arr.length];
        for (int i = 0; i < arr.length; i++)
            reversed[i] = arr[arr.length - 1 - i];
        System.out.println("Развёрнутый:   " + Arrays.toString(reversed));

        // Сортировать и вывести отсортированный массив.
        int[] sorted = arr.clone();
        Arrays.sort(sorted);
        System.out.println("Отсортированный: " + Arrays.toString(sorted));

        System.out.println();
    }

    // Перегрузить метод sum для двух, трёх и четырёх чисел
    public static int sum(int a, int b)            { return a + b; }
    public static int sum(int a, int b, int c)     { return a + b + c; }
    public static int sum(int a, int b, int c, int d) { return a + b + c + d; }

    public static void task18() {
        System.out.println("sum(2, 3)          = " + sum(2, 3));
        System.out.println("sum(2, 3, 4)       = " + sum(2, 3, 4));
        System.out.println("sum(2, 3, 4, 5)    = " + sum(2, 3, 4, 5));

        System.out.println();
    }

    public static void task19() {
        // Создать тестовые классы с разными уровнями доступа и продемонстрировать их работу
        EncDemo encDemo = new EncDemo();
        encDemo.publicMethod();       // public - доступен везде
        encDemo.packageMethod();      // package-private - тот же пакет
        // encDemo.privateMethod();   // ошибка компиляции
        encDemo.callPrivate();        // через public-метод-«обёртку»

        EncDemo1 encDemo1 = new EncDemo1();
        encDemo1.accessProtected();     // protected - из наследника

        System.out.println("Поля:");
        System.out.println("publicField    = " + encDemo.publicField);
        System.out.println("packageField   = " + encDemo.packageField);
        // System.out.println(encDemo.protectedField);   // не наследник
        // System.out.println(encDemo.privateField);     // private

        System.out.println();
    }
}
