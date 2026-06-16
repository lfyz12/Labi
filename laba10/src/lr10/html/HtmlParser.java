package lr10.html;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * HTML-парсер для извлечения новостей с веб-страницы.
 * Поддерживает: парсинг страницы, запись в файл, повторные попытки при ошибках.
 * Использует библиотеку Jsoup.
 */
public class HtmlParser {

    private static final String URL = "http://fat.urfu.ru/index.html";
    private static final String OUTPUT_FILE = "src/lr10/html/news.txt";
    private static final int MAX_RETRIES = 3;
    private static final long RETRY_DELAY_MS = 5000;

    public static void main(String[] args) {
        System.out.println("=== HTML Парсер ===\n");

        List<NewsItem> newsItems = null;

        // Попытки подключения к сайту с повторами
        for (int attempt = 1; attempt <= MAX_RETRIES; attempt++) {
            try {
                System.out.println("Попытка " + attempt + ": Подключение к сайту...");
                newsItems = fetchNews(URL);
                System.out.println("Данные успешно получены.");
                break;
            } catch (IOException e) {
                System.err.println("Ошибка подключения к сайту. "
                        + (attempt < MAX_RETRIES
                        ? "Попытка переподключения через 5 секунд..."
                        : "Все попытки исчерпаны."));
                if (attempt < MAX_RETRIES) {
                    try {
                        Thread.sleep(RETRY_DELAY_MS);
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                        break;
                    }
                }
            }
        }

        // Если данные не получены
        if (newsItems == null || newsItems.isEmpty()) {
            System.out.println("Не удалось получить данные после " + MAX_RETRIES + " попыток.");
            return;
        }

        System.out.println("Найдено " + newsItems.size() + " новостей.\n");

        // Запись в файл
        try {
            saveToFile(newsItems);
            System.out.println("Новости сохранены в файл '" + OUTPUT_FILE + "'.\n");

            // Вывод содержимого файла
            System.out.println("Содержимое файла '" + OUTPUT_FILE + "':");
            System.out.println("---");
            printFileContent();
            System.out.println("---");

        } catch (IOException e) {
            System.err.println("Ошибка записи в файл: " + e.getMessage());
        }
    }

    /**
     * Парсинг HTML-страницы и извлечение новостей.
     */
    private static List<NewsItem> fetchNews(String url) throws IOException {
        List<NewsItem> newsItems = new ArrayList<>();

        // Подключение к сайту и парсинг HTML
        Document document = Jsoup.connect(url).get();

        // Извлечение элементов новостей (адаптировано под структуру fat.urfu.ru)
        Elements newsElements = document.select("div.news-item, tr.news-row, div.item, article");

        // Если стандартные селекторы не сработали, пробуем универсальные
        if (newsElements.isEmpty()) {
            newsElements = document.select("table tr");
        }

        for (Element element : newsElements) {
            // Попытка извлечь дату и тему из различных тегов
            String date = extractDate(element);
            String topic = extractTopic(element);

            if (!topic.isEmpty()) {
                newsItems.add(new NewsItem(date, topic));
            }
        }

        return newsItems;
    }

    /**
     * Извлечение даты из элемента новости.
     */
    private static String extractDate(Element element) {
        // Пробуем найти дату в разных местах
        Element dateElement = element.selectFirst("span.date, td.date, time, .news-date, .date");
        if (dateElement != null) {
            return dateElement.text().trim();
        }
        // Попытка извлечь из атрибута time
        Element timeElement = element.selectFirst("time");
        if (timeElement != null) {
            String datetime = timeElement.attr("datetime");
            if (!datetime.isEmpty()) {
                return datetime;
            }
            return timeElement.text().trim();
        }
        return "Дата неизвестна";
    }

    /**
     * Извлечение темы новости из элемента.
     */
    private static String extractTopic(Element element) {
        // Пробуем найти тему в разных местах
        Element topicElement = element.selectFirst(
                "a.title, h2, h3, .news-title, .title, td a, a[href]");
        if (topicElement != null) {
            return topicElement.text().trim();
        }
        // Если есть ссылка — берём текст ссылки
        Element link = element.selectFirst("a");
        if (link != null) {
            return link.text().trim();
        }
        return element.text().trim();
    }

    /**
     * Сохранение списка новостей в текстовый файл.
     */
    private static void saveToFile(List<NewsItem> newsItems) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(OUTPUT_FILE))) {
            for (int i = 0; i < newsItems.size(); i++) {
                NewsItem item = newsItems.get(i);
                writer.write("Дата: " + item.getDate());
                writer.newLine();
                writer.write("Тема: " + item.getTopic());
                writer.newLine();
                if (i < newsItems.size() - 1) {
                    writer.newLine();
                }
            }
        }
    }

    /**
     * Вывод содержимого файла в консоль.
     */
    private static void printFileContent() throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(OUTPUT_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        }
    }

    /**
     * Внутренний класс для представления новости.
     */
    static class NewsItem {
        private final String date;
        private final String topic;

        public NewsItem(String date, String topic) {
            this.date = date;
            this.topic = topic;
        }

        public String getDate() { return date; }
        public String getTopic() { return topic; }
    }
}
