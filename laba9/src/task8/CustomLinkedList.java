package task8;

/**
 * Задание 8 — Собственный односвязный список.
 *
 * Методы с использованием циклов:
 *   - createHead(int[] data)   — создание списка с головы
 *   - createTail(int[] data)   — создание списка с хвоста
 *   - toString()               — строковое представление
 *   - AddFirst(int value)      — добавление в начало
 *   - AddLast(int value)       — добавление в конец
 *   - Insert(int index, int v) — вставка по индексу
 *   - RemoveFirst()            — удаление первого элемента
 *   - RemoveLast()             — удаление последнего элемента
 *   - Remove(int index)        — удаление по индексу
 *
 * Методы с использованием рекурсии:
 *   - createHeadRec(int[] data, int index)
 *   - createTailRec(int[] data, int index)
 *   - toStringRec(Node current)
 *
 * Обработка граничных случаев:
 *   - пустой список
 *   - список из одного элемента
 *   - некорректный индекс
 *
 * Запуск: javac -d out src/task8/CustomLinkedList.java && java -cp out task8.CustomLinkedList
 */
public class CustomLinkedList {

    /**
     * Узел односвязного списка.
     */
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }

        Node(int data, Node next) {
            this.data = data;
            this.next = next;
        }
    }

    private Node head; // головной узел списка

    /**
     * Конструктор — создаёт пустой список.
     */
    CustomLinkedList() {
        this.head = null;
    }

    // ══════════════════════════════════════════════════════════
    // МЕТОДЫ С ИСПОЛЬЗОВАНИЕМ ЦИКЛОВ
    // ══════════════════════════════════════════════════════════

    /**
     * Создание списка из массива с головы (head insertion).
     * Каждый новый элемент становится новым head.
     * Итоговый порядок: обратный по отношению к массиву.
     * Временная сложность: O(N).
     *
     * @param data массив значений
     */
    void createHead(int[] data) {
        head = null;
        // Идём от последнего элемента к первому — тогда порядок совпадёт с массивом
        for (int i = data.length - 1; i >= 0; i--) {
            Node newNode = new Node(data[i], head);
            head = newNode;
        }
    }

    /**
     * Создание списка из массива с хвоста (tail insertion).
     * Каждый новый элемент добавляется в конец.
     * Итоговый порядок: такой же, как в массиве.
     * Временная сложность: O(N^2) без tail-указателя, O(N) с ним.
     *
     * @param data массив значений
     */
    void createTail(int[] data) {
        head = null;
        Node tail = null;
        for (int value : data) {
            Node newNode = new Node(value);
            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                tail = newNode;
            }
        }
    }

    /**
     * Строковое представление списка (итеративное).
     * Временная сложность: O(N).
     *
     * @return строка вида "[1 -> 2 -> 3]"
     */
    @Override
    public String toString() {
        if (head == null) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        Node current = head;
        while (current != null) {
            sb.append(current.data);
            if (current.next != null) {
                sb.append(" -> ");
            }
            current = current.next;
        }
        sb.append("]");
        return sb.toString();
    }

    /**
     * Добавление элемента в начало списка.
     * Временная сложность: O(1).
     *
     * @param value значение для добавления
     */
    void AddFirst(int value) {
        Node newNode = new Node(value, head);
        head = newNode;
    }

    /**
     * Добавление элемента в конец списка.
     * Временная сложность: O(N) — нужно дойти до хвоста.
     *
     * @param value значение для добавления
     */
    void AddLast(int value) {
        Node newNode = new Node(value);
        if (head == null) {
            head = newNode;
            return;
        }
        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
    }

    /**
     * Вставка элемента по индексу.
     * Временная сложность: O(N).
     *
     * @param index позиция для вставки (0-based)
     * @param value значение для вставки
     * @throws IndexOutOfBoundsException если индекс некорректен
     */
    void Insert(int index, int value) {
        if (index < 0) {
            throw new IndexOutOfBoundsException("Индекс не может быть отрицательным: " + index);
        }
        if (index == 0) {
            AddFirst(value);
            return;
        }
        Node current = head;
        for (int i = 0; i < index - 1; i++) {
            if (current == null) {
                throw new IndexOutOfBoundsException("Индекс за пределами списка: " + index);
            }
            current = current.next;
        }
        if (current == null) {
            throw new IndexOutOfBoundsException("Индекс за пределами списка: " + index);
        }
        Node newNode = new Node(value, current.next);
        current.next = newNode;
    }

    /**
     * Удаление первого элемента.
     * Временная сложность: O(1).
     *
     * @throws RuntimeException если список пуст
     */
    void RemoveFirst() {
        if (head == null) {
            throw new RuntimeException("Невозможно удалить из пустого списка");
        }
        head = head.next;
    }

    /**
     * Удаление последнего элемента.
     * Временная сложность: O(N).
     *
     * @throws RuntimeException если список пуст
     */
    void RemoveLast() {
        if (head == null) {
            throw new RuntimeException("Невозможно удалить из пустого списка");
        }
        if (head.next == null) {
            head = null;
            return;
        }
        Node current = head;
        while (current.next.next != null) {
            current = current.next;
        }
        current.next = null;
    }

    /**
     * Удаление элемента по индексу.
     * Временная сложность: O(N).
     *
     * @param index позиция элемента для удаления (0-based)
     * @throws IndexOutOfBoundsException если индекс некорректен
     */
    void Remove(int index) {
        if (index < 0) {
            throw new IndexOutOfBoundsException("Индекс не может быть отрицательным: " + index);
        }
        if (head == null) {
            throw new IndexOutOfBoundsException("Список пуст, индекс: " + index);
        }
        if (index == 0) {
            RemoveFirst();
            return;
        }
        Node current = head;
        for (int i = 0; i < index - 1; i++) {
            if (current.next == null) {
                throw new IndexOutOfBoundsException("Индекс за пределами списка: " + index);
            }
            current = current.next;
        }
        if (current.next == null) {
            throw new IndexOutOfBoundsException("Индекс за пределами списка: " + index);
        }
        current.next = current.next.next;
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

    /**
     * Проверка на пустоту.
     */
    boolean isEmpty() {
        return head == null;
    }

    // ══════════════════════════════════════════════════════════
    // МЕТОДЫ С ИСПОЛЬЗОВАНИЕМ РЕКУРСИИ
    // ══════════════════════════════════════════════════════════

    /**
     * Рекурсивное создание списка с головы.
     * Элементы вставляются рекурсивно: сначала идём вглубь, потом создаём узлы.
     *
     * @param data  массив значений
     * @param index текущий индекс
     */
    void createHeadRec(int[] data, int index) {
        if (index < 0) {   // базовый случай
            return;
        }
        // Сначала рекурсивно обработаем предыдущие элементы
        createHeadRec(data, index - 1);
        // Затем добавим текущий элемент в голову
        AddFirst(data[index]);
    }

    /**
     * Рекурсивное создание списка с хвоста.
     *
     * @param data  массив значений
     * @param index текущий индекс
     */
    void createTailRec(int[] data, int index) {
        if (index >= data.length) {  // базовый случай
            return;
        }
        AddLast(data[index]);
        createTailRec(data, index + 1); // рекурсивный переход к следующему
    }

    /**
     * Рекурсивное строковое представление списка.
     *
     * @param current текущий узел
     * @return строковое представление от текущего узла до конца
     */
    String toStringRec(Node current) {
        if (current == null) {           // базовый случай: конец списка
            return "";
        }
        String rest = toStringRec(current.next); // рекурсивно получаем остаток
        if (rest.isEmpty()) {
            return String.valueOf(current.data);
        }
        return current.data + " -> " + rest;
    }

    /**
     * Обёртка для toStringRec — вызывает рекурсивный метод от head.
     */
    public String toRecursiveString() {
        String inner = toStringRec(head);
        return inner.isEmpty() ? "[]" : "[" + inner + "]";
    }

    // ══════════════════════════════════════════════════════════
    // Демонстрация всех методов
    // ══════════════════════════════════════════════════════════
    public static void main(String[] args) {
        int[] testData = {10, 20, 30, 40, 50};

        // ── Тест createHead ──
        System.out.println("=== createHead (итеративное, с головы) ===");
        CustomLinkedList list = new CustomLinkedList();
        list.createHead(testData);
        System.out.println("  " + list);
        System.out.println("  Размер: " + list.size());

        // ── Тест createTail ──
        System.out.println("\n=== createTail (итеративное, с хвоста) ===");
        list = new CustomLinkedList();
        list.createTail(testData);
        System.out.println("  " + list);
        System.out.println("  Размер: " + list.size());

        // ── Тест createHeadRec ──
        System.out.println("\n=== createHeadRec (рекурсивное, с головы) ===");
        CustomLinkedList listRecHead = new CustomLinkedList();
        listRecHead.createHeadRec(testData, testData.length - 1);
        System.out.println("  " + listRecHead);

        // ── Тест createTailRec ──
        System.out.println("\n=== createTailRec (рекурсивное, с хвоста) ===");
        CustomLinkedList listRecTail = new CustomLinkedList();
        listRecTail.createTailRec(testData, 0);
        System.out.println("  " + listRecTail);

        // ── Тест toStringRec ──
        System.out.println("\n=== toStringRec (рекурсивный вывод) ===");
        System.out.println("  " + listRecTail.toRecursiveString());

        // ── Тест AddFirst и AddLast ──
        System.out.println("\n=== AddFirst(5) и AddLast(60) ===");
        list = new CustomLinkedList();
        list.createTail(testData);
        System.out.println("  До:     " + list);
        list.AddFirst(5);
        list.AddLast(60);
        System.out.println("  После:  " + list);

        // ── Тест Insert ──
        System.out.println("\n=== Insert(2, 25) — вставка по индексу ===");
        System.out.println("  До:     " + list);
        list.Insert(2, 25);
        System.out.println("  После:  " + list);

        // ── Тест RemoveFirst ──
        System.out.println("\n=== RemoveFirst ===");
        System.out.println("  До:     " + list);
        list.RemoveFirst();
        System.out.println("  После:  " + list);

        // ── Тест RemoveLast ──
        System.out.println("\n=== RemoveLast ===");
        System.out.println("  До:     " + list);
        list.RemoveLast();
        System.out.println("  После:  " + list);

        // ── Тест Remove по индексу ──
        System.out.println("\n=== Remove(2) — удаление по индексу ===");
        System.out.println("  До:     " + list);
        list.Remove(2);
        System.out.println("  После:  " + list);

        // ══ Тестирование граничных случаев ══
        System.out.println("\n═══════════════════════════════════════");
        System.out.println("══ Тестирование граничных случаев ══");
        System.out.println("═══════════════════════════════════════");

        // --- Пустой список ---
        System.out.println("\n--- Пустой список ---");
        CustomLinkedList empty = new CustomLinkedList();
        System.out.println("  toString: " + empty);
        System.out.println("  toRecursiveString: " + empty.toRecursiveString());
        System.out.println("  isEmpty: " + empty.isEmpty());
        System.out.println("  size: " + empty.size());

        // --- Список из одного элемента ---
        System.out.println("\n--- Список из одного элемента ---");
        CustomLinkedList single = new CustomLinkedList();
        single.AddFirst(42);
        System.out.println("  " + single);
        single.RemoveFirst();
        System.out.println("  После RemoveFirst: " + single);

        // --- Некорректный индекс ---
        System.out.println("\n--- Некорректный индекс ---");
        CustomLinkedList errList = new CustomLinkedList();
        errList.createTail(new int[]{1, 2, 3});

        try {
            errList.Insert(-1, 99);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("  Insert(-1, 99): " + e.getMessage());
        }

        try {
            errList.Insert(100, 99);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("  Insert(100, 99): " + e.getMessage());
        }

        try {
            errList.Remove(100);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("  Remove(100): " + e.getMessage());
        }

        try {
            CustomLinkedList emptyErr = new CustomLinkedList();
            emptyErr.RemoveFirst();
        } catch (RuntimeException e) {
            System.out.println("  RemoveFirst на пустом: " + e.getMessage());
        }

        try {
            CustomLinkedList emptyErr2 = new CustomLinkedList();
            emptyErr2.RemoveLast();
        } catch (RuntimeException e) {
            System.out.println("  RemoveLast на пустом: " + e.getMessage());
        }

        // --- Полный цикл: от создания до удаления всех элементов ---
        System.out.println("\n--- Полный цикл жизни списка ---");
        CustomLinkedList full = new CustomLinkedList();
        full.createTail(new int[]{1, 2, 3, 4, 5});
        System.out.println("  Создан:      " + full);
        full.RemoveFirst();
        System.out.println("  RemoveFirst: " + full);
        full.RemoveLast();
        System.out.println("  RemoveLast:  " + full);
        full.Remove(1);
        System.out.println("  Remove(1):   " + full);
        full.RemoveFirst();
        System.out.println("  RemoveFirst: " + full);
        full.RemoveFirst();
        System.out.println("  RemoveFirst: " + full);
        System.out.println("  isEmpty:     " + full.isEmpty());
    }
}
