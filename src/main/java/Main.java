package main.java;

public class Main {
    public static void main(String[] args) {
        Task14();
    }

    public static void Task14() {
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
    }
}