package task2;

import java.util.Scanner;

/**
 * Задание 2 — Рекурсивный перевод целого числа в двоичную систему счисления.
 *
 * Требования:
 *  - без Integer.toBinaryString()
 *  - только рекурсия
 *
 * Алгоритм:
 *   1. Базовый случай: если число < 2, оно само является двоичной цифрой (0 или 1).
 *   2. Рекурсивный шаг: делим число на 2, рекурсивно обрабатываем частное,
 *      затем добавляем остаток от деления (это текущий бит).
 *
 * Временная сложность: O(log N) — на каждом шаге число делится на 2.
 * Глубина стека: O(log N).
 *
 * Пример вывода:
 *   Введите целое число: 42
 *   42 в двоичной системе: 101010
 *
 * Запуск: javac -d out src/task2/BinaryConverter.java && java -cp out task2.BinaryConverter
 */
public class BinaryConverter {

    /**
     * Рекурсивный перевод неотрицательного числа в двоичную строку.
     *
     * @param number исходное число (>= 0)
     * @return строка двоичного представления
     */
    static String toBinary(int number) {
        // Базовый случай: число меньше 2 — это одна двоичная цифра
        if (number < 2) {
            return String.valueOf(number);
        }
        // Рекурсивный шаг: рекурсивно получаем старшие биты, добавляем младший
        return toBinary(number / 2) + (number % 2);
    }

    /**
     * Рекурсивный перевод отрицательного числа (дополнительный код).
     * Для отрицательных чисел выводим знак минус и модуль числа.
     */
    static String toBinarySigned(int number) {
        if (number < 0) {
            return "-" + toBinary(-number);
        }
        return toBinary(number);
    }

    // ══════════════════════════════════════════════
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите целое число: ");
        int number = scanner.nextInt();

        String result = toBinarySigned(number);
        System.out.println(number + " в двоичной системе: " + result);

        // Проверка через стандартный метод
        System.out.println("Проверка (Integer.toBinaryString): " + Integer.toBinaryString(number));

        scanner.close();
    }
}
