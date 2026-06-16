package lr10.json;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

import java.io.*;
import java.util.Iterator;

/**
 * JSON-парсер для работы с библиотекой книг.
 * Поддерживает: добавление, поиск, удаление книг.
 * Использует библиотеку json-simple.
 */
public class JsonParser {

    private static final String FILE_PATH = "src/lr10/json/books.json";

    @SuppressWarnings("unchecked")
    public static void main(String[] args) {
        System.out.println("=== JSON Парсер ===\n");

        try {
            // Шаг 1: Вывод начального списка книг
            System.out.println("--- Начальный список книг ---");
            printBooks();

            // Шаг 2: Поиск книг по автору
            System.out.println("\n--- Поиск книг автора 'Лев Толстой' ---");
            JSONArray foundBooks = searchByAuthor("Лев Толстой");
            System.out.println("Найдено " + foundBooks.size() + " книга:");
            printBookArray(foundBooks);

            // Шаг 3: Добавление новой книги
            System.out.println("\n--- Добавление книги 'Преступление и наказание' ---");
            addBook("Преступление и наказание", "Федор Достоевский", "1866");
            System.out.println("Книга успешно добавлена.");

            // Шаг 4: Удаление книги
            System.out.println("\n--- Удаление книги 'Мастер и Маргарита' ---");
            boolean removed = deleteBook("Мастер и Маргарита");
            if (removed) {
                System.out.println("Книга успешно удалена.");
            } else {
                System.out.println("Книга не найдена.");
            }

            // Шаг 5: Вывод итогового списка
            System.out.println("\n--- Итоговый список книг ---");
            printBooks();

        } catch (Exception e) {
            System.err.println("Ошибка: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Создание начального JSON-файла с книгами.
     */
    @SuppressWarnings("unchecked")
    public static void createInitialFile() throws IOException {
        JSONObject root = new JSONObject();
        JSONArray booksArray = new JSONArray();

        booksArray.add(createBookObject("Война и мир", "Лев Толстой", "1869"));
        booksArray.add(createBookObject("Мастер и Маргарита", "Михаил Булгаков", "1967"));
        booksArray.add(createBookObject("Анна Каренина", "Лев Толстой", "1877"));

        root.put("books", booksArray);
        saveToFile(root);
    }

    /**
     * Создание JSON-объекта книги.
     */
    @SuppressWarnings("unchecked")
    private static JSONObject createBookObject(String title, String author, String year) {
        JSONObject book = new JSONObject();
        book.put("title", title);
        book.put("author", author);
        book.put("year", year);
        return book;
    }

    /**
     * Чтение JSON-файла и возврат корневого объекта.
     */
    private static JSONObject readJsonFile() throws Exception {
        File file = new File(FILE_PATH);

        // Если файла нет — создаём начальный
        if (!file.exists()) {
            createInitialFile();
        }

        JSONParser parser = new JSONParser();
        return (JSONObject) parser.parse(new FileReader(file));
    }

    /**
     * Поиск книг по автору (без учёта регистра) с использованием stream и filter.
     */
    @SuppressWarnings("unchecked")
    public static JSONArray searchByAuthor(String author) throws Exception {
        JSONObject root = readJsonFile();
        JSONArray booksArray = (JSONArray) root.get("books");
        JSONArray result = new JSONArray();

        booksArray.stream()
                .filter(obj -> {
                    JSONObject book = (JSONObject) obj;
                    String bookAuthor = (String) book.get("author");
                    return bookAuthor.toLowerCase().contains(author.toLowerCase());
                })
                .forEach(result::add);

        return result;
    }

    /**
     * Добавление новой книги и сохранение в файл.
     */
    @SuppressWarnings("unchecked")
    public static void addBook(String title, String author, String year) throws Exception {
        JSONObject root = readJsonFile();
        JSONArray booksArray = (JSONArray) root.get("books");
        booksArray.add(createBookObject(title, author, year));
        saveToFile(root);
    }

    /**
     * Удаление книги по названию с использованием Iterator.remove().
     */
    @SuppressWarnings("unchecked")
    public static boolean deleteBook(String title) throws Exception {
        JSONObject root = readJsonFile();
        JSONArray booksArray = (JSONArray) root.get("books");
        boolean removed = false;

        Iterator<?> iterator = booksArray.iterator();
        while (iterator.hasNext()) {
            JSONObject book = (JSONObject) iterator.next();
            if (title.equals(book.get("title"))) {
                iterator.remove();
                removed = true;
                break;
            }
        }

        if (removed) {
            saveToFile(root);
        }
        return removed;
    }

    /**
     * Сохранение JSON-объекта в файл.
     */
    private static void saveToFile(JSONObject root) throws IOException {
        try (FileWriter writer = new FileWriter(FILE_PATH)) {
            writer.write(root.toJSONString());
            writer.flush();
        }
    }

    /**
     * Вывод всех книг из файла в консоль.
     */
    public static void printBooks() throws Exception {
        JSONObject root = readJsonFile();
        JSONArray booksArray = (JSONArray) root.get("books");
        printBookArray(booksArray);
    }

    /**
     * Вывод массива книг в консоль.
     */
    private static void printBookArray(JSONArray booksArray) {
        int index = 1;
        for (Object obj : booksArray) {
            JSONObject book = (JSONObject) obj;
            System.out.println(index + ". " + book.get("title") + " - "
                    + book.get("author") + " (" + book.get("year") + ")");
            index++;
        }
    }
}
