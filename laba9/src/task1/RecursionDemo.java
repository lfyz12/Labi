package task1;

/**
 * Задание 1 — Демонстрация рекурсии: 5 примеров
 *
 * Пример 1: Рекурсивный вывод последовательности 1..N
 * Пример 2: Вывод в обратном порядке N..1
 * Пример 3: Демонстрация глубины рекурсии
 * Пример 4: Вычисление факториала
 * Пример 5: Числа Фибоначчи (+ дерево рекурсивных вызовов)
 *
 * Запуск: javac -d out src/task1/RecursionDemo.java && java -cp out task1.RecursionDemo
 */
public class RecursionDemo {

    // ──────────────────────────────────────────────
    // Пример 1. Рекурсивный вывод последовательности 1..N
    // ──────────────────────────────────────────────
    // Алгоритм: печатаем текущее число, затем вызываем себя для следующего.
    // Базовый случай: если current > N — возврат.
    // Временная сложность: O(N) — один рекурсивный вызов на каждое число.
    // Глубина стека: O(N).
    static void printSequence(int current, int n) {
        if (current > n) {           // базовый случай
            return;
        }
        System.out.print(current + " ");
        printSequence(current + 1, n); // рекурсивный шаг
    }

    // ──────────────────────────────────────────────
    // Пример 2. Вывод в обратном порядке N..1
    // ──────────────────────────────────────────────
    // Алгоритм: сначала рекурсивно идём до конца (N), затем печатаем при возврате.
    // Временная сложность: O(N).
    // Глубина стека: O(N).
    static void printReverse(int current, int n) {
        if (current > n) {           // базовый случай
            return;
        }
        printReverse(current + 1, n); // сначала идём в глубину
        System.out.print(current + " "); // затем печатаем при «отматывании» стека
    }

    // ──────────────────────────────────────────────
    // Пример 3. Демонстрация глубины рекурсии
    // ──────────────────────────────────────────────
    // Алгоритм: на каждом уровне увеличиваем счётчик глубины.
    // При входе — инкрементируем, при выходе — декрементируем.
    // Временная сложность: O(N).
    static int maxDepth = 0;

    static void demonstrateDepth(int current, int depth) {
        if (current == 0) {
            maxDepth = 0;
        }
        depth++;
        if (depth > maxDepth) {
            maxDepth = depth;
        }
        System.out.println("  Вызов: current=" + current + ", текущая глубина=" + depth);

        if (current > 0) {
            demonstrateDepth(current - 1, depth);
        } else {
            System.out.println("  → Максимальная глубина рекурсии: " + maxDepth);
        }
    }

    // ──────────────────────────────────────────────
    // Пример 4. Вычисление факториала N!
    // ──────────────────────────────────────────────
    // Алгоритм: factorial(N) = N * factorial(N-1), factorial(0) = 1.
    // Временная сложность: O(N).
    // Глубина стека: O(N).
    static long factorial(int n) {
        if (n <= 1) {                // базовый случай: 0! = 1! = 1
            return 1;
        }
        return n * factorial(n - 1); // рекурсивный шаг
    }

    // ──────────────────────────────────────────────
    // Пример 5. Числа Фибоначчи
    // ──────────────────────────────────────────────
    // Алгоритм: fib(N) = fib(N-1) + fib(N-2), fib(0)=0, fib(1)=1.
    // Временная сложность: O(2^N) — экспоненциальная (двойные вычисления).
    // Глубина стека: O(N).
    static long fibonacci(int n) {
        if (n <= 0) return 0;       // базовый случай
        if (n == 1) return 1;       // базовый случай
        return fibonacci(n - 1) + fibonacci(n - 2); // два рекурсивных вызова
    }

    // ──────────────────────────────────────────────
    // Бонус: Дерево рекурсивных вызовов Фибоначчи
    // ──────────────────────────────────────────────
    // Выводим в консоль каждый вызов с отступами, чтобы визуализировать дерево.
    static void fibonacciTree(int n, int depth) {
        String indent = "  ".repeat(depth); // отступ = 2 пробела × уровень глубины
        if (n <= 1) {
            System.out.println(indent + "fib(" + n + ") = " + n);
            return;
        }
        System.out.println(indent + "fib(" + n + ") → вызов fib(" + (n - 1) + ") + fib(" + (n - 2) + ")");
        fibonacciTree(n - 1, depth + 1); // левое поддерево
        fibonacciTree(n - 2, depth + 1); // правое поддерево
    }

    // ══════════════════════════════════════════════
    // main — демонстрация всех 5 примеров
    // ══════════════════════════════════════════════
    public static void main(String[] args) {
        int n = 5;

        // --- Пример 1 ---
        System.out.println("══ Пример 1: Рекурсивный вывод последовательности 1.." + n);
        System.out.print("  ");
        printSequence(1, n);
        System.out.println("\n");

        // --- Пример 2 ---
        System.out.println("══ Пример 2: Вывод в обратном порядке " + n + "..1");
        System.out.print("  ");
        printReverse(1, n);
        System.out.println("\n");

        // --- Пример 3 ---
        System.out.println("══ Пример 3: Глубина рекурсии");
        demonstrateDepth(5, 0);
        System.out.println();

        // --- Пример 4 ---
        System.out.println("══ Пример 4: Факториал " + n + "!");
        System.out.println("  " + n + "! = " + factorial(n));
        System.out.println();

        // --- Пример 5 ---
        System.out.println("══ Пример 5: Числа Фибоначчи (первые " + (n + 1) + " чисел)");
        System.out.print("  ");
        for (int i = 0; i <= n; i++) {
            System.out.print("fib(" + i + ")=" + fibonacci(i) + " ");
        }
        System.out.println("\n");

        // --- Бонус: дерево вызовов ---
        int fibN = 5;
        System.out.println("══ Бонус: Дерево рекурсивных вызовов fib(" + fibN + ")");
        fibonacciTree(fibN, 0);
    }
}
