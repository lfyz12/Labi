package lr10.excel;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.*;
import java.util.Scanner;

/**
 * Excel-парсер для работы с файлами формата XLSX.
 * Поддерживает: создание, чтение файла с обработкой ошибок.
 * Использует библиотеку Apache POI.
 */
public class ExcelParser {

    private static final String FILE_PATH = "src/lr10/excel/products.xlsx";
    private static final String SHEET_NAME = "Товары";

    public static void main(String[] args) {
        System.out.println("=== Excel Парсер ===\n");

        // Шаг 1: Создание Excel-файла
        try {
            System.out.println("--- Создание Excel-файла 'products.xlsx' ---");
            createExcelFile();
            System.out.println("Файл успешно создан с 3 товарами.\n");
        } catch (Exception e) {
            System.err.println("Ошибка создания файла: " + e.getMessage());
            return;
        }

        // Шаг 2: Чтение Excel-файла
        System.out.println("--- Чтение Excel-файла 'products.xlsx' ---");
        try {
            readExcelFile(FILE_PATH, SHEET_NAME);
        } catch (FileNotFoundException e) {
            System.err.println("Ошибка: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Ошибка чтения файла: " + e.getMessage());
        }

        // Шаг 3: Проверка обработки ошибок
        System.out.println("\n--- Проверка обработки ошибок ---");
        testErrorHandling();
    }

    /**
     * Создание Excel-файла с данными о товарах.
     */
    @SuppressWarnings("unchecked")
    public static void createExcelFile() throws IOException {
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet(SHEET_NAME);

        // Заголовки столбцов
        String[] headers = {"Название", "Характеристика", "Стоимость"};
        Row headerRow = sheet.createRow(0);
        CellStyle headerStyle = workbook.createCellStyle();
        Font headerFont = workbook.createFont();
        headerFont.setBold(true);
        headerStyle.setFont(headerFont);

        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
            cell.setCellStyle(headerStyle);
        }

        // Данные о товарах
        String[][] products = {
                {"Ноутбук", "Intel Core i7, 16GB RAM", "1500"},
                {"Телефон", "128GB, 6.7\" экран", "800"},
                {"Книга", "500 страниц", "25"}
        };

        for (int i = 0; i < products.length; i++) {
            Row row = sheet.createRow(i + 1);
            for (int j = 0; j < products[i].length; j++) {
                Cell cell = row.createCell(j);
                cell.setCellValue(products[i][j]);
            }
        }

        // Автоподбор ширины столбцов
        for (int i = 0; i < headers.length; i++) {
            sheet.autoSizeColumn(i);
        }

        // Сохранение файла
        try (FileOutputStream fos = new FileOutputStream(FILE_PATH)) {
            workbook.write(fos);
        }
        workbook.close();
    }

    /**
     * Чтение Excel-файла и вывод данных в консоль.
     */
    public static void readExcelFile(String filePath, String sheetName) throws IOException {
        File file = new File(filePath);

        // Проверка существования файла
        if (!file.exists()) {
            throw new FileNotFoundException(
                    "Файл '" + filePath + "' не найден. Проверьте путь к файлу: " + file.getAbsolutePath());
        }

        // Проверка расширения файла
        if (!filePath.toLowerCase().endsWith(".xlsx")) {
            throw new IllegalArgumentException(
                    "Некорректный формат файла. Ожидается формат XLSX");
        }

        FileInputStream fis = new FileInputStream(file);
        Workbook workbook = new XSSFWorkbook(fis);

        // Проверка наличия листа
        Sheet sheet = workbook.getSheet(sheetName);
        if (sheet == null) {
            StringBuilder availableSheets = new StringBuilder();
            for (int i = 0; i < workbook.getNumberOfSheets(); i++) {
                if (i > 0) availableSheets.append(", ");
                availableSheets.append(workbook.getSheetName(i));
            }
            workbook.close();
            throw new NullPointerException(
                    "Лист с именем '" + sheetName + "' не найден. Доступные листы: " + availableSheets);
        }

        // Чтение и вывод данных
        System.out.println("Содержимое файла:");
        for (Row row : sheet) {
            StringBuilder rowContent = new StringBuilder();
            for (int i = 0; i < row.getLastCellNum(); i++) {
                Cell cell = row.getCell(i);
                String value = getCellValue(cell);
                if (i > 0) rowContent.append(" | ");
                rowContent.append(value);
            }
            System.out.println(rowContent);
        }

        workbook.close();
        fis.close();
    }

    /**
     * Получение строкового значения ячейки.
     */
    private static String getCellValue(Cell cell) {
        if (cell == null) {
            return "";
        }
        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue();
            case NUMERIC:
                double numValue = cell.getNumericCellValue();
                // Если число целое — выводим без дробной части
                if (numValue == (long) numValue) {
                    return String.valueOf((long) numValue);
                }
                return String.valueOf(numValue);
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());
            case FORMULA:
                try {
                    return cell.getStringCellValue();
                } catch (Exception e) {
                    return String.valueOf(cell.getNumericCellValue());
                }
            default:
                return "";
        }
    }

    /**
     * Тестирование обработки ошибок.
     */
    private static void testErrorHandling() {
        Scanner scanner = new Scanner(System.in);

        // Тест 1: Несуществующий файл
        System.out.println("Попытка чтения несуществующего файла...");
        try {
            readExcelFile("missing.xlsx", SHEET_NAME);
        } catch (FileNotFoundException e) {
            System.out.println("Ошибка: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        // Запрос пути у пользователя
        System.out.print("Введите путь к файлу (или 'exit' для выхода): ");
        String inputPath = scanner.nextLine().trim();

        if ("exit".equalsIgnoreCase(inputPath) || "выход".equalsIgnoreCase(inputPath)) {
            System.out.println("Программа завершена.");
            scanner.close();
            return;
        }

        // Попытка чтения по введённому пути
        try {
            readExcelFile(inputPath, SHEET_NAME);
        } catch (FileNotFoundException e) {
            System.out.println("Ошибка: " + e.getMessage());
        } catch (NullPointerException e) {
            System.out.println("Ошибка: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        scanner.close();
    }
}
