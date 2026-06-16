package lr10.xml;

import org.w3c.dom.*;
import javax.xml.parsers.*;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * XML-парсер для работы с библиотекой книг.
 * Поддерживает: добавление, поиск, удаление книг.
 */
public class XmlParser {

    private static final String FILE_PATH = "src/lr10/xml/books.xml";

    public static void main(String[] args) {
        System.out.println("=== XML Парсер ===\n");

        try {
            // Шаг 1: Вывод начального списка книг
            System.out.println("--- Начальный список книг ---");
            List<Book> books = readBooks();
            printBooks(books);

            // Шаг 2: Добавление новой книги
            System.out.println("\n--- Добавление книги '1984' - Джордж Оруэлл (1949) ---");
            addBook("1984", "Джордж Оруэлл", "1949");
            System.out.println("Книга успешно добавлена.");

            // Шаг 3: Поиск книг по автору или году
            System.out.println("\n--- Поиск книг по автору 'Толстой' или году '1967' ---");
            List<Book> foundBooks = searchBooks("Толстой", "1967");
            System.out.println("Найдено " + foundBooks.size() + " книги:");
            printBooks(foundBooks);

            // Шаг 4: Удаление книги по названию
            System.out.println("\n--- Удаление книги 'Мастер и Маргарита' ---");
            boolean removed = deleteBook("Мастер и Маргарита");
            if (removed) {
                System.out.println("Книга успешно удалена.");
            } else {
                System.out.println("Книга не найдена.");
            }

            // Шаг 5: Вывод итогового списка
            System.out.println("\n--- Итоговый список книг ---");
            books = readBooks();
            printBooks(books);

        } catch (Exception e) {
            System.err.println("Ошибка: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Чтение всех книг из XML-файла.
     */
    public static List<Book> readBooks() throws Exception {
        List<Book> books = new ArrayList<>();
        File xmlFile = new File(FILE_PATH);

        // Создание парсера DOM
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document document = builder.parse(xmlFile);
        document.getDocumentElement().normalize();

        // Получение всех элементов book
        NodeList nodeList = document.getElementsByTagName("book");

        for (int i = 0; i < nodeList.getLength(); i++) {
            Element element = (Element) nodeList.item(i);
            String title = getTagValue("title", element);
            String author = getTagValue("author", element);
            String year = getTagValue("year", element);
            books.add(new Book(title, author, year));
        }
        return books;
    }

    /**
     * Добавление новой книги в XML-файл.
     */
    public static void addBook(String title, String author, String year) throws Exception {
        File xmlFile = new File(FILE_PATH);
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document document = builder.parse(xmlFile);
        document.getDocumentElement().normalize();

        // Создание нового элемента book
        Element bookElement = document.createElement("book");

        Element titleElement = document.createElement("title");
        titleElement.setTextContent(title);

        Element authorElement = document.createElement("author");
        authorElement.setTextContent(author);

        Element yearElement = document.createElement("year");
        yearElement.setTextContent(year);

        bookElement.appendChild(titleElement);
        bookElement.appendChild(authorElement);
        bookElement.appendChild(yearElement);

        // Добавление к корневому элементу
        document.getDocumentElement().appendChild(bookElement);

        // Сохранение изменений
        saveDocument(document);
    }

    /**
     * Поиск книг по автору (без учёта регистра) или году издания.
     */
    public static List<Book> searchBooks(String authorKeyword, String year) throws Exception {
        List<Book> allBooks = readBooks();

        return allBooks.stream()
                .filter(book -> {
                    boolean matchAuthor = authorKeyword != null && !authorKeyword.isEmpty()
                            && book.getAuthor().toLowerCase().contains(authorKeyword.toLowerCase());
                    boolean matchYear = year != null && !year.isEmpty()
                            && book.getYear().equals(year);
                    return matchAuthor || matchYear;
                })
                .collect(Collectors.toList());
    }

    /**
     * Удаление книги по названию.
     */
    public static boolean deleteBook(String title) throws Exception {
        File xmlFile = new File(FILE_PATH);
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document document = builder.parse(xmlFile);
        document.getDocumentElement().normalize();

        NodeList nodeList = document.getElementsByTagName("book");
        boolean found = false;

        for (int i = 0; i < nodeList.getLength(); i++) {
            Node node = nodeList.item(i);
            if (node.getNodeType() == Node.ELEMENT_NODE) {
                Element element = (Element) node;
                String bookTitle = getTagValue("title", element);
                if (bookTitle.equals(title)) {
                    node.getParentNode().removeChild(node);
                    found = true;
                    break;
                }
            }
        }

        if (found) {
            saveDocument(document);
        }
        return found;
    }

    /**
     * Сохранение DOM-документа в XML-файл.
     */
    private static void saveDocument(Document document) throws TransformerException {
        TransformerFactory transformerFactory = TransformerFactory.newInstance();
        Transformer transformer = transformerFactory.newTransformer();
        transformer.setOutputProperty(OutputKeys.INDENT, "yes");
        transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "2");
        DOMSource source = new DOMSource(document);
        StreamResult result = new StreamResult(new File(FILE_PATH));
        transformer.transform(source, result);
    }

    /**
     * Вспомогательный метод для получения текстового значения тега.
     */
    private static String getTagValue(String tag, Element element) {
        NodeList nodeList = element.getElementsByTagName(tag);
        if (nodeList.getLength() > 0) {
            Node node = nodeList.item(0);
            if (node != null) {
                return node.getTextContent();
            }
        }
        return "";
    }

    /**
     * Вывод списка книг в консоль.
     */
    private static void printBooks(List<Book> books) {
        for (int i = 0; i < books.size(); i++) {
            Book b = books.get(i);
            System.out.println((i + 1) + ". " + b.getTitle() + " - " + b.getAuthor() + " (" + b.getYear() + ")");
        }
    }

    /**
     * Внутренний класс для представления книги.
     */
    static class Book {
        private String title;
        private String author;
        private String year;

        public Book(String title, String author, String year) {
            this.title = title;
            this.author = author;
            this.year = year;
        }

        public String getTitle() { return title; }
        public String getAuthor() { return author; }
        public String getYear() { return year; }
    }
}
