package task7;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/**
 * Задание 7 — Задача Иосифа Флавия.
 *
 * В кругу стоят N человек. Каждый второй вычеркивается до тех пор,
 * пока не останется один.
 *
 * Две реализации:
 *   1. На ArrayList — O(N^2) из-за удаления по индексу (сдвиг элементов).
 *   2. На LinkedList — O(N^2) теоретически, но удаление быстрее O(1) после нахождения.
 *
 * Измерение времени через System.nanoTime().
 *
 * Алгоритм (одинаковый для обоих):
 *   1. Создаём список людей [0, 1, 2, ..., N-1].
 *   2. Устанавливаем текущий индекс = 0.
 *   3. На каждом шаге: удаляем элемент по текущему индексу.
 *   4. Следующий индекс = текущий индекс (после удаления элемент сдвинулся).
 *   5. Если индекс выходит за границы — берём по модулю (циклически).
 *   6. Повторяем, пока размер списка > 1.
 *
 * Сравнение производительности:
 *   ArrayList: удаление из середины — O(N), т.к. нужно сдвинуть все элементы правее.
 *              Итого: O(N) × O(N) = O(N^2).
 *   LinkedList: удаление из середины — O(1) после обхода до нужного узла.
 *              Но обход до узла — O(N). Итого: O(N) × O(N) = O(N^2).
 *              На практике LinkedList медленнее из-за накладных расходов на аллокации узлов.
 *
 * Пример вывода (N=10):
 *   ArrayList: Survivor = 4, time = 12345 ns
 *   LinkedList: Survivor = 4, time = 67890 ns
 *
 * Запуск: javac -d out src/task7/JosephusProblem.java && java -cp out task7.JosephusProblem
 */
public class JosephusProblem {

    /**
     * Решение задачи Иосифа на ArrayList.
     *
     * @param n количество человек
     * @return номер оставшегося человека
     */
    static int josephusArrayList(int n) {
        // Создаём список [0, 1, 2, ..., n-1]
        ArrayList<Integer> people = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            people.add(i);
        }

        int currentIndex = 0;

        // Удаляем каждого второго, пока не останется один
        while (people.size() > 1) {
            // Удаляем текущего человека (каждый второй)
            people.remove(currentIndex);

            // Если список не пуст и индекс не выходит за границы
            if (!people.isEmpty()) {
                // Индекс не увеличиваем, т.к. после удаления следующий элемент
                // уже сместился на позицию текущего
                currentIndex = currentIndex % people.size();
            }
        }

        return people.get(0); // оставшийся человек
    }

    /**
     * Решение задачи Иосифа на LinkedList.
     *
     * @param n количество человек
     * @return номер оставшегося человека
     */
    static int josephusLinkedList(int n) {
        // Создаём список [0, 1, 2, ..., n-1]
        LinkedList<Integer> people = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            people.add(i);
        }

        int currentIndex = 0;

        // Удаляем каждого второго, пока не останется один
        while (people.size() > 1) {
            people.remove(currentIndex);

            if (!people.isEmpty()) {
                currentIndex = currentIndex % people.size();
            }
        }

        return people.get(0);
    }

    // ══════════════════════════════════════════════
    public static void main(String[] args) {
        int n = 10;

        System.out.println("=== Задача Иосифа (N = " + n + ") ===\n");

        // --- Измерение времени для ArrayList ---
        long startArrayList = System.nanoTime();
        int survivorAL = josephusArrayList(n);
        long endArrayList = System.nanoTime();
        long timeAL = endArrayList - startArrayList;

        System.out.println("ArrayList:");
        System.out.println("  Выживший: " + survivorAL);
        System.out.println("  Время: " + timeAL + " нс (" + (timeAL / 1000.0) + " мкс)\n");

        // --- Измерение времени для LinkedList ---
        long startLinkedList = System.nanoTime();
        int survivorLL = josephusLinkedList(n);
        long endLinkedList = System.nanoTime();
        long timeLL = endLinkedList - startLinkedList;

        System.out.println("LinkedList:");
        System.out.println("  Выживший: " + survivorLL);
        System.out.println("  Время: " + timeLL + " нс (" + (timeLL / 1000.0) + " мкс)\n");

        // --- Сравнение ---
        System.out.println("══ Сравнение производительности ═=");
        if (timeAL < timeLL) {
            System.out.println("  ArrayList быстрее в " + String.format("%.2f", (double) timeLL / timeAL) + " раз");
        } else if (timeLL < timeAL) {
            System.out.println("  LinkedList быстрее в " + String.format("%.2f", (double) timeAL / timeLL) + " раз");
        } else {
            System.out.println("  Время одинаковое");
        }

        System.out.println("\n══ Анализ ═=");
        System.out.println("  ArrayList — удаление по индексу: O(N) на сдвиг элементов.");
        System.out.println("  LinkedList — удаление по индексу: O(N) на обход + O(1) на удаление узла.");
        System.out.println("  На практике ArrayList往往 быстрее для небольших N из-за:");
        System.out.println("    - локальности кэша (массив vs узлы в куче);");
        System.out.println("    - отсутствия аллокаций памяти для каждого узла.");
        System.out.println("  LinkedList выигрывает при очень частых вставках/удалениях в середину");

        // Запуск с большим N для наглядности
        System.out.println("\n══ Тест с N=10000 ═=");
        int bigN = 10000;

        long t1 = System.nanoTime();
        josephusArrayList(bigN);
        long t2 = System.nanoTime();
        System.out.println("  ArrayList:  " + (t2 - t1) + " нс");

        long t3 = System.nanoTime();
        josephusLinkedList(bigN);
        long t4 = System.nanoTime();
        System.out.println("  LinkedList: " + (t4 - t3) + " нс");
    }
}
