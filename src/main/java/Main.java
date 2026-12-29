package main.java;

import main.java.calculator.SafeCalculator;
import main.java.vehicle.Car;
import main.java.vehicle.FuelType;
import main.java.vehicle.Garage;
import main.java.vehicle.Loadable;
import main.java.vehicle.Refuelable;
import main.java.vehicle.Truck;
import main.java.vehicle.Vehicle;
import main.java.vehicle.VehicleType;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        task14();
        task15();
        task17();
        task18();
        task19();
        task20_21();
        task22();
        task23();
        task24();
        task25();
    }

    /**
     * 1. Проверить, является ли число чётным <br>
     * 2. Найти максимум из двух чисел <br>
     * 3. Определить знак числа <br>
     * 4. Вывести, високосный год или нет
     */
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

    /**
     * 1. Объявить все 8 примитивных типов и вывести их значения <br>
     * 2. Создать константу для числа π и посчитать площадь круга
     */
    public static void task15() {
        // 1. Объявить все 8 примитивных типов и вывести их значения
        byte b = 127;          // 1 байт,  -128..127
        short s = 32000;        // 2 байта, -32768..32767
        int i = 2_000_000;    // 4 байта
        long l = 9_000_000_000L; // 8 байт
        float f = 3.14f;        // 4 байта
        double d = 3.1415926535; // 8 байт
        char c = 'A';          // 2 байта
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
        final double PRICE_PER_KG = 250.50;
        final double DISCOUNT = 0.10;
        final int MIN_KG_FOR_DISCOUNT = 10;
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

    /**
     * 1. Найти первое число от 10, кратное 7, пропуская чётные <br>
     * 2. Заполнить массив из 10 случайных чисел 1..100,
     * вывести, найти сумму, среднее, максимум, минимум.
     * Посчитать количество чётных и нечётных.
     * Развернуть массив и вывести его.
     * Сортировать и вывести отсортированный массив.
     */
    public static void task17() {
        // 1. Найти первое число от 10, кратное 7, пропуская чётные
        int found = -1;
        for (int n = 10; n <= 1000; n++) {
            if (n % 2 == 0) continue;
            if (n % 7 == 0) {
                found = n;
                break;
            }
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
            if (x % 2 == 0) even++;
            else odd++;
        }
        double avg = (double) sum / arr.length;

        System.out.println("Сумма:      " + sum);
        System.out.println("Среднее:   " + avg);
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

    public static int sum(int a, int b) {
        return a + b;
    }

    public static int sum(int a, int b, int c) {
        return a + b + c;
    }

    public static int sum(int a, int b, int c, int d) {
        return a + b + c + d;
    }

    /**
     * Перегрузить метод sum для двух, трёх и четырёх чисел.
     */
    public static void task18() {
        System.out.println("sum(2, 3)          = " + sum(2, 3));
        System.out.println("sum(2, 3, 4)       = " + sum(2, 3, 4));
        System.out.println("sum(2, 3, 4, 5)    = " + sum(2, 3, 4, 5));

        System.out.println();
    }

    /**
     * Создать тестовые классы с разными уровнями доступа и продемонстрировать их работу.
     */
    public static void task19() {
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

    /**
     * 1. Создать иерархию классов: <br>
     * Vehicle (родитель)  <br>
     * ├── Car          <br>
     * └── Truck        <br>
     * 2. Добавить абстрактные классы и интерфейсы к созданному в ДЗ с транспортом проекту.
     */
    public static void task20_21() {
        // Vehicle vehicle = new Vehicle("Toyota Camry", 2021);     // Абстрактный класс нельзя инициализировать

        Object[] fleet = {  // Класс Object от которого наследуются все классы в Java, поэтому в массив Object[] можно записать любой объект
                new Car("Toyota Camry", 2021),
                new Truck("Volvo FH", 2018, 20000)
        };

        for (Object o : fleet) {
            System.out.println(o);   // Метод .toString() класса Object (без переопределения для каждого объекта выводит его полное имя)

            // Также важны методы Object .hashCode() и .equals(), правильное переопределение которых позволяет эффективно сравнивать объекты между собой

            // Объект класса Object можно явно приводить к нижестоящим по иерархии классам, вплоть до класса от которого он изначально создавался
            if (o instanceof Vehicle v) {       // Проверка является ли объект экземпляром класса Vehicle и явное приведение к нему (Java 16)
                System.out.println(v.getInfo());
                v.move();
                System.out.printf("Расход топлива: %.2f л/100км%n", v.fuelConsumption());
                System.out.println(v.getInfo());
            }

            if (o instanceof Refuelable r) {    // Проверка имплементирует ли объект интерфейс Refuelable и явное приведение к нему (Java 16)
                r.refuel(25);
            }

            if (o instanceof Loadable l) {      // Проверка имплементирует ли объект интерфейс Loadable и явное приведение к нему (Java 16)
                System.out.println("Макс. груз: " + l.getMaxLoad() + " кг");
                l.load(21000);
                l.load(20000);
            }

            if (o instanceof Car c) {           // Проверка является ли объект экземпляром класса Car и явное приведение к нему (Java 16)
                c.carryPassengers(4);
            }

            Vehicle v = (Vehicle) o;            // Явное приведение объекта к классу Vehicle без проверки
            System.out.println(v.getInfo());
            v.move();
            System.out.println(v.getInfo());
            v.move();
            System.out.printf("Расход топлива: %.2f л/100км%n", v.fuelConsumption());
            System.out.println(v.getInfo());
            System.out.println("---");
        }

        System.out.println();
    }

    /**
     * Добавить использование енамов и дженериков к проекту с транспортом.
     */
    public static void task22() {
        // Enum-утилиты
        System.out.println("Типы ТС:");
        for (VehicleType t : VehicleType.values()) {
            System.out.printf("  %-12s множитель налога: %.1f%n",
                    t.getDisplayName(), t.getTaxMultiplier());
        }
        System.out.println("По имени: " +
                VehicleType.fromDisplayName("Грузовик"));

        System.out.println("\nТопливо:");
        for (FuelType f : FuelType.values()) {
            System.out.printf("  %-10s %.1f руб/л  eco=%s%n",
                    f.getDisplayName(), f.getPricePerLiter(), f.isEcoFriendly());
        }

        // Garages
        Garage<Car> carGarage = new Garage<>("Легковые");
        Garage<Truck> truckGarage = new Garage<>("Грузовые");

        carGarage.add(new Car("Toyota Camry", 2021, FuelType.PETROL));
        carGarage.add(new Car("VW Passat", 2019, FuelType.DIESEL));

        truckGarage.add(new Truck("Volvo FH", 2018, FuelType.DIESEL, 20000));
        truckGarage.add(new Truck("MAN TGX", 2020, FuelType.DIESEL, 25000));

        carGarage.printReport();
        truckGarage.printReport();

        // Generic-поиск по enum
        System.out.println("\nМашины на бензине в гараже:");
        carGarage.findWhere(c -> c.getFuelType() == FuelType.PETROL)
                .forEach(c -> System.out.println("  " + c.getBrand()));

        // Суммарный налог
        System.out.printf("%nНалог легковых (ставка 1000): %.0f руб%n",
                carGarage.totalTax(1000));
        System.out.printf("Налог грузовиков:              %.0f руб%n",
                truckGarage.totalTax(1000));

        System.out.println();
    }

    /**
     * Написать калькулятор, который корректно обрабатывает все возможные ошибки: деление на ноль, неверный ввод, переполнение.
     */
    public static void task23() {
        SafeCalculator.start();

        System.out.println();
    }

    /**
     * ArrayList — список покупок.
     * Добавить метод, который удаляет все вхождения заданного элемента.
     */
    public static void task24() {
        ShoppingList list = new ShoppingList();

        list.add("молоко");
        list.add("хлеб");
        list.add("молоко");
        list.add("яйца");
        list.add("молоко");
        list.add("сыр");
        list.add("хлеб");

        System.out.println("Исходный список:");
        list.print();

        int removed = list.removeAll("молоко");
        System.out.println("Удалено вхождений 'молоко': " + removed);

        System.out.println("После удаления:");
        list.print();

        int notFound = list.removeAll("масло");
        System.out.println("Удалено вхождений 'масло': " + notFound);

        System.out.println();
    }

    /**
     * 1. Создать Iterator — удаление чётных чисел <br>
     * 2. Из List<List<String>> получить плоский List<String> без дубликатов, отсортированный по длине
     */
    public static void task25() {
        // 1. Создать Iterator — удаление чётных чисел
        List<Integer> numbers = new ArrayList<>(List.of(
                1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 12, 15, 20
        ));
        System.out.println("Исходный список: " + numbers);

        // Удаляем чётные через Iterator
        Iterator<Integer> it = numbers.iterator();
        while (it.hasNext()) {
            Integer n = it.next();
            if (n % 2 == 0) {
                it.remove();   // безопасное удаление во время итерации
            }
        }

        System.out.println("Без чётных:      " + numbers);

        // 2. Из List<List<String>> получить плоский List<String> без дубликатов, отсортированный по длине
        List<List<String>> nested = List.of(
                List.of("apple", "fig", "banana"),
                List.of("kiwi", "apple", "cherry"),
                List.of("fig", "plum", "banana", "date")
        );
        System.out.println("Исходный: " + nested);

        // Stream API
        List<String> flat = nested.stream()
                .flatMap(List::stream)                         // 1. разворачиваем
                .distinct()                                     // 2. убираем дубликаты
                .sorted(Comparator.comparingInt(String::length) // 3. по длине
                        .thenComparing(Comparator.naturalOrder())) // при равенстве — алфавит
                .toList();

        System.out.println("Плоский:  " + flat);
    }
}
