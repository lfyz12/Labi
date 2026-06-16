package task4;

/**
 * Задание 4 — Односвязный список (пример 1 из раздела 2).
 *
 * Алгоритм:
 *   1. Создаём узел (Node) — объект с полем data и ссылкой next.
 *   2. Формируем список, устанавливая ссылки next вручную.
 *   3. Проходим по списку, начиная с head, пока next != null.
 *
 * Временная сложность:
 *   - Создание: O(1) на каждый узел, итого O(N).
 *   - Вывод: O(N) — один проход.
 *
 * Точки для breakpoint в отладчике:
 *   1. Строка 38 — после создания головного узла (head = new Node(10, null)):
 *      проверяем, что head != null и head.data == 10.
 *   2. Строка 45 — после присвоения second.next = third:
 *      проверяем, что second.next указывает на третий узел.
 *   3. Строка 58 — внутри цикла while при current = third (последний узел):
 *      проверяем, что current.next == null.
 *
 * Пример вывода:
 *   Односвязный список: 10 -> 20 -> 30 -> null
 *
 * Запуск: javac -d out src/task4/SimpleLinkedList.java && java -cp out task4.SimpleLinkedList
 */
public class SimpleLinkedList {

    /**
     * Узел односвязного списка.
     * Содержит данные и ссылку на следующий узел.
     */
    static class Node {
        int data;     // данные узла
        Node next;    // ссылка на следующий узел

        /**
         * Конструктор узла.
         *
         * @param data значение узла
         * @param next ссылка на следующий узел (или null для последнего)
         */
        Node(int data, Node next) {
            this.data = data;
            this.next = next;
        }
    }

    /**
     * Рекурсивный вывод содержимого списка.
     *
     * @param current текущий узел
     */
    static void printList(Node current) {
        if (current == null) {        // базовый случай: конец списка
            System.out.print("null");
            return;
        }
        System.out.print(current.data);
        if (current.next != null) {
            System.out.print(" -> ");
        }
        printList(current.next);      // рекурсивный переход к следующему узлу
    }

    // ══════════════════════════════════════════════
    // main
    // ══════════════════════════════════════════════
    public static void main(String[] args) {

        // --- Создание односвязного списка ---
        // Узел 3: data=30, next=null (последний)
        Node third = new Node(30, null);                    // ТОЧКА BREAKPOINT #1: отладка создания узла

        // Узел 2: data=20, next -> узел 3
        Node second = new Node(20, third);

        // Узел 1 (head): data=10, next -> узел 2
        Node head = new Node(10, second);                   // ТОЧКА BREAKPOINT #2: head создана

        // --- Дополнительное изменение: вставка между second и third ---
        second.next = new Node(25, third);                  // ТОЧКА BREAKPOINT #3: проверка ссылки

        // --- Вывод списка ---
        System.out.print("Односвязный список: ");
        printList(head);                                   // ТОЧКА BREAKPOINT #4: начало вывода
        System.out.println();

        // --- Итеративный обход для демонстрации ---
        System.out.println("\nИтеративный обход:");
        Node current = head;                               // ТОЧКА BREAKPOINT #5: начало итеративного обхода
        while (current != null) {
            System.out.println("  Узел: " + current.data);
            current = current.next;
        }
    }
}
