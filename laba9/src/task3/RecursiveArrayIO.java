package task3;

import java.util.Scanner;

/**
 * Задание 3 — Рекурсивный ввод и вывод массива целых чисел.
 *
 * Требования:
 *  - ввод массива — рекурсией
 *  - вывод массива — рекурсией
 *  - циклы for и while НЕ используются для этих операций
 *
 * Алгоритм ввода:
 *   Базовый случай: если индекс >= длины массива, завершаем.
 *   Рекурсивный шаг: читаем элемент, записываем по индексу, вызываем себя для индекса+1.
 *
 * Алгоритм вывода:
 *   Базовый случай: если индекс >= длины массива, завершаем.
 *   Рекурсивный шаг: печатаем элемент по индексу, вызываем себя для индекса+1.
 *
 * Временная сложность ввода: O(N).
 * Временная сложность вывода: O(N).
 * Глубина стека: O(N) для обоих.
 *
 * Пример вывода:
 *   Введите размер массива: 5
 *   Введите 5 целых чисел:
 *   Элемент [0]: 10
 *   Элемент [1]: 20
 *   Элемент [2]: 30
 *   Элемент [3]: 40
 *   Элемент [4]: 50
 *   Массив: [10, 20, 30, 40, 50]
 *
 * Запуск: javac -d out src/task3/RecursiveArrayIO.java && java -cp out task3.RecursiveArrayIO
 */
public class RecursiveArrayIO {

    /**
     * Рекурсивный ввод массива с клавиатуры.
     *
     * @param array  массив для заполнения
     * @param index  текущий индекс (0-based)
     * @param scanner объект Scanner для чтения ввода
     */
    static void inputArray(int[] array, int index, Scanner scanner) {
        // Базовый случай: все элементы заполнены
        if (index >= array.length) {
            return;
        }
        // Рекурсивный шаг: читаем элемент и переходим к следующему
        System.out.print("  Элемент [" + index + "]: ");
        array[index] = scanner.nextInt();
        inputArray(array, index + 1, scanner);
    }

    /**
     * Рекурсивный вывод массива через запятую.
     *
     * @param array массив для вывода
     * @param index текущий индекс (0-based)
     */
    static void printArray(int[] array, int index) {
        // Базовый случай: дошли до конца
        if (index >= array.length) {
            return;
        }
        // Рекурсивный шаг: печатаем элемент с разделителем
        if (index > 0) {
            System.out.print(", ");
        }
        System.out.print(array[index]);
        printArray(array, index + 1);
    }

    /**
     * Рекурсивный вывод массива в обратном порядке.
     *
     * @param array массив для вывода
     * @param index текущий индекс
     */
    static void printArrayReverse(int[] array, int index) {
        if (index < 0) {
            return;
        }
        if (index < array.length - 1) {
            System.out.print(", ");
        }
        System.out.print(array[index]);
        printArrayReverse(array, index - 1);
    }

    // ══════════════════════════════════════════════
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите размер массива: ");
        int size = scanner.nextInt();
        int[] array = new int[size];

        System.out.println("Введите " + size + " целых чисел:");
        inputArray(array, 0, scanner);

        System.out.print("Массив (прямой порядок):  ");
        System.out.print("[");
        printArray(array, 0);
        System.out.println("]");

        System.out.print("Массив (обратный порядок): ");
        System.out.print("[");
        printArrayReverse(array, array.length - 1);
        System.out.println("]");

        scanner.close();
    }
}
