package task5;

/**
 * Задание 5б — Построение односвязного списка с хвоста (tail insertion).
 *
 * Алгоритм «с хвоста»:
 *   Каждый новый узел добавляется в конец списка.
 *   Нужно либо хранить ссылку на tail, либо проходить список каждый раз.
 *   Порядок элементов совпадает с порядком вставки.
 *
 *   Пример: вставка 1, 2, 3, 4, 5
 *   Список: 1 -> 2 -> 3 -> 4 -> 5 -> null
 *
 * Временная сложность вставки: O(N) без указателя tail (проход до конца).
 * С указателем tail: O(1).
 * Общая сложность построения N элементов: O(N^2) без tail, O(N) с tail.
 *
 * Точки для breakpoint в отладчике:
 *   1. Строка 70 — в методе addLast: afterLast.next = newNode.
 *      Проверяем, что узел-предшественник корректно связан с новым.
 *   2. Строка 86 — в цикле printList: current == null (конец списка).
 *      Проверяем, что last.next == null.
 *   3. Строка 93 — в методе addLast: head == null (первый элемент).
 *      Проверяем, что head устанавливается при добавлении первого узла.
 *
 * Пример вывода:
 *   Список (с хвоста): 1 -> 2 -> 3 -> 4 -> 5 -> null
 *
 * Запуск: javac -d out src/task5/LinkedListFromTail.java && java -cp out task5.LinkedListFromTail
 */
public class LinkedListFromTail {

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
     * Список с указателями head и tail.
     */
    static class LinkedList {
        Node head; // голова списка
        Node tail; // хвост списка (для O(1) вставки в конец)

        LinkedList() {
            this.head = null;
            this.tail = null;
        }

        /**
         * Вставка элемента в хвост списка.
         * Без указателя tail: O(N).
         * С указателем tail: O(1).
         *
         * @param value значение для вставки
         */
        void addLast(int value) {
            Node newNode = new Node(value, null);

            if (head == null) {                    // ТОЧКА BREAKPOINT #1: список пуст — head == null
                head = newNode;                    // первый элемент становится и head, и tail
                tail = newNode;
                return;
            }

            tail.next = newNode;                   // ТОЧКА BREAKPOINT #2: связываем старый tail с новым узлом
            tail = newNode;                        // обновляем tail
        }

        /**
         * Итеративный вывод списка.
         */
        void printList() {
            Node current = head;
            while (current != null) {
                System.out.print(current.data);
                if (current.next != null) {
                    System.out.print(" -> ");
                }
                current = current.next;
            }
            System.out.println(" -> null");       // ТОЧКА BREAKPOINT #3: current == null
        }

        /**
         * Вставка элемента в голову (для сравнения).
         */
        void addFirst(int value) {
            Node newNode = new Node(value, head);
            head = newNode;
            if (tail == null) {
                tail = newNode;
            }
        }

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
        System.out.println("=== Задание 5б: Построение списка с ХВОСТА ===\n");

        LinkedList list = new LinkedList();

        // Вставка 1, 2, 3, 4, 5 — в итоге список: 1 -> 2 -> 3 -> 4 -> 5
        for (int i = 1; i <= 5; i++) {
            list.addLast(i);
            System.out.println("После вставки " + i + " (addLast):");
            System.out.print("  Список: ");
            list.printList();
        }

        System.out.println("\nИтоговый список:");
        list.printList();
        System.out.println("Размер: " + list.size());

        // Дополнительная демонстрация: добавление в голову и хвост
        System.out.println("\n--- Дополнительная демонстрация ---");
        list.addFirst(0);
        list.addLast(6);
        System.out.print("После addFirst(0) и addLast(6): ");
        list.printList();
    }
}
