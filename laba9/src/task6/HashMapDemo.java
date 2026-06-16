package task6;

import java.util.HashMap;
import java.util.Map;

/**
 * Задание 6 — Работа с HashMap<Integer, String> из 10 элементов.
 *
 * Операции:
 *   1. Найти строки, у которых ключ > 5.
 *   2. Если ключ == 0, вывести строку.
 *   3. Вывести строки через запятую.
 *   4. Перемножить все ключи, где длина строки > 5.
 *
 * Временная сложность:
 *   - Создание HashMap: O(N).
 *   - Обход всех элементов: O(N).
 *   - Получение по ключу: O(1) в среднем.
 *   - Итого: O(N).
 *
 * Пример вывода:
 *   Созданная HashMap:
 *     {0=zero, 1=one, 2=two, 3=three, 4=four, 5=five, 6=six, 7=seven, 8=eight, 9=nine}
 *   Строки с ключом > 5:
 *     6 -> six
 *     7 -> seven
 *     8 -> eight
 *     9 -> nine
 *   Значение при ключе == 0: zero
 *   Все строки через запятую: zero, one, two, three, four, five, six, seven, eight, nine
 *   Произведение ключей (длина строки > 5): 7 * 8 = 56
 *
 * Запуск: javac -d out src/task6/HashMapDemo.java && java -cp out task6.HashMapDemo
 */
public class HashMapDemo {

    public static void main(String[] args) {

        // ── Создание HashMap с 10 элементами ──
        HashMap<Integer, String> map = new HashMap<>();
        map.put(0, "zero");
        map.put(1, "one");
        map.put(2, "two");
        map.put(3, "three");
        map.put(4, "four");
        map.put(5, "five");
        map.put(6, "six");
        map.put(7, "seven");
        map.put(8, "eight");
        map.put(9, "nine");

        System.out.println("=== HashMap из 10 элементов ===");
        System.out.println("Содержимое: " + map);
        System.out.println();

        // ── 1. Найти строки, у которых ключ > 5 ──
        System.out.println("══ 1. Строки с ключом > 5:");
        map.forEach((key, value) -> {
            if (key > 5) {
                System.out.println("  " + key + " -> " + value);
            }
        });
        System.out.println();

        // ── 2. Если ключ == 0, вывести строку ──
        System.out.println("══ 2. Значение при ключе == 0:");
        if (map.containsKey(0)) {
            System.out.println("  " + map.get(0));
        } else {
            System.out.println("  Ключ 0 не найден");
        }
        System.out.println();

        // ── 3. Вывести строки через запятую ──
        System.out.println("══ 3. Все строки через запятую:");
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            if (!sb.isEmpty()) {
                sb.append(", ");
            }
            sb.append(entry.getValue());
        }
        System.out.println("  " + sb);
        System.out.println();

        // ── 4. Перемножить все ключи, где длина строки > 5 ──
        System.out.println("══ 4. Произведение ключей, где длина строки > 5:");
        long product = 1;
        boolean found = false;
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            if (entry.getValue().length() > 5) {
                System.out.println("  Ключ=" + entry.getKey() + ", строка=\"" + entry.getValue()
                        + "\", длина=" + entry.getValue().length());
                product *= entry.getKey();
                found = true;
            }
        }
        if (found) {
            System.out.println("  Произведение ключей: " + product);
        } else {
            System.out.println("  Нет строк длиной > 5");
        }
    }
}
