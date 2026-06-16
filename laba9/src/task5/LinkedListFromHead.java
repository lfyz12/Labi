package task5;

/**
 * Задание 5а — Построение односвязного списка с головы (head insertion).
 *
 * Алгоритм «с головы»:
 *   Каждый новый узел становится новым head.
 *   Новый узел ссылается на старый head.
 *   Порядок элементов в списке будет обратным по отношению к порядку вставки.
 *
 *   Пример: вставка 1, 2, 3, 4, 5
 *   Список: 5 -> 4 -> 3 -> 2 -> 1 -> null
 *
 * Временная сложность вставки: O(1) — просто меняем head.
 * Общая сложность построения N элементов: O(N).
 *
 * Точки для breakpoint в отладчике:
 *   1. Строка 54 — в методе addFirst: head = newNode (после присвоения).
 *      Проверяем, что newHead.data == вставленное значение.
 *   2. Строка 60 — в цикле printList: при current == head.
 *      Проверяем, что head указывает на последний вставленный элемент.
 *   3. Строка 66 — после цикла printList: current == null.
 *      Убеждаемся, что дошли до конца списка.
 *
 * Пример вывода:
 *   Список (с головы): 5 -> 4 -> 3 -> 2 -> 1 -> null
 *
 * Запуск: javac -d out src/task5/LinkedListFromHead.java && java -cp out task5.LinkedListFromHead
 */
public class LinkedListFromHead {

    /**
     * Узел односвязного списка.
     */
    static class Node {
        int data;
        Node next;

        Node(int data, Node next) {
            this.data = data;
            this.next = next;
        }
    }

    /**
     * Список с единственным полем — head (голова).
     */
    static class LinkedList {
        Node head; // головной узел

        /**
         * Конструктор пустого списка.
         */
        LinkedList() {
            this.head = null;
        }

        /**
         * Вставка элемента в голову списка — O(1).
         *
         * @param value значение для вставки
         */
        void addFirst(int value) {
            Node newNode = new Node(value, head); // новый узел ссылается на старый head
            head = newNode;                        // обновляем head
            // ТОЧКА BREAKPOINT #1: head = newNode (проверить что head.data == value)
        }

        /**
         * Итеративный вывод списка.
         */
        void printList() {
            Node current = head;                   // ТОЧКА BREAKPOINT #2: current == head
            while (current != null) {
                System.out.print(current.data);
                if (current.next != null) {
                    System.out.print(" -> ");
                }
                current = current.next;
            }
            System.out.println(" -> null");       // ТОЧКА BREAKPOINT #3: current == null, конец списка
        }

        /**
         * Получение размера списка.
         */
        int size() {
            int count = 0;
            Node current = head;
            while (current != null) {
                count++;
                current = current.next;
            }
            return count;
        }
    }

    // ══════════════════════════════════════════════
    public static void main(String[] args) {
        System.out.println("=== Задание 5а: Построение списка с ГОЛОВЫ ===\n");

        LinkedList list = new LinkedList();

        // Вставка 1, 2, 3, 4, 5 — в итоге список: 5 -> 4 -> 3 -> 2 -> 1
        for (int i = 1; i <= 5; i++) {
            list.addFirst(i);
            System.out.println("После вставки " + i + " (addFirst):");
            System.out.print("  Список: ");
            list.printList();
        }

        System.out.println("\nИтоговый список: ");
        list.printList();
        System.out.println("Размер: " + list.size());
    }
}
