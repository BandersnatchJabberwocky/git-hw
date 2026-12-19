package main.java.calculator;

import java.util.Scanner;

public class SafeCalculator {
    private static final Scanner scanner = new Scanner(System.in);

    /**
     * Запуск калькулятора.
     */
    public static void start() {
        System.out.println("=== Безопасный калькулятор ===");
        System.out.println("Операции: + - * /");
        System.out.println("Введите 'q' для выхода\n");

        while (true) {
            try {
                // Чтение первого числа
                String firstInput = readToken("Первое число (или q для выхода): ");
                if (firstInput.equalsIgnoreCase("q")) {
                    System.out.println("До свидания!");
                    break;
                }
                long a = parseLong(firstInput);

                // Чтение операции
                String op = readToken("Операция (+, -, *, /): ");

                // Чтение второго числа
                long b = parseLong(readToken("Второе число: "));

                // Вычисление
                String result = calculate(a, b, op);
                System.out.println("Результат: " + result + "\n");

            } catch (NumberFormatException e) {
                System.out.println("Ошибка ввода: '" + e.getMessage()
                        + "' — не целое число в диапазоне long\n");
            } catch (ArithmeticException e) {
                System.out.println("Арифметическая ошибка: " + e.getMessage() + "\n");
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage() + "\n");
            }
        }
    }

    // Вспомогательные методы

    /**
     * Чтение следующего элемента во входное строке
     */
    private static String readToken(String prompt) {
        System.out.print(prompt);
        return scanner.next().trim();
    }

    /**
     * Парсинг long с явной ошибкой ввода.
     */
    private static long parseLong(String input) {
        try {
            return Long.parseLong(input);
        } catch (NumberFormatException e) {
            // пробрасываем с исходной строкой - её и покажем пользователю
            throw new NumberFormatException(input);
        }
    }

    /**
     * Вычисление с защитой от переполнения.
     */
    private static String calculate(long a, long b, String op) {
        switch (op) {
            case "+":
                // Math.addExact выбрасывает ArithmeticException при переполнении long
                return String.valueOf(Math.addExact(a, b));

            case "-":
                return String.valueOf(Math.subtractExact(a, b));

            case "*":
                return String.valueOf(Math.multiplyExact(a, b));

            case "/":
                if (b == 0) {
                    throw new ArithmeticException("деление на ноль!");
                }
                // Особый случай: Long.MIN_VALUE / -1 переполняет long
                if (a == Long.MIN_VALUE && b == -1) {
                    throw new ArithmeticException(
                            "переполнение: Long.MIN_VALUE / -1");
                }
                if (a % b == 0) {
                    return String.valueOf(a / b);       // точное деление
                } else {
                    return String.format("%.4f", (double) a / b); // дробный результат
                }

            default:
                throw new IllegalArgumentException(
                        "Неподдерживаемая операция: '" + op + "'");
        }
    }
}
