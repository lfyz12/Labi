import java.util.InputMismatchException;
import java.util.Scanner;

public class Lab13 {

    // ======================== ЧАСТЬ 1: Исправленные примеры ========================

    static void example01() {
        try {
            System.out.println("0");
            throw new RuntimeException("Непроверяемая ошибка");
        } catch (RuntimeException e) {
            System.out.println("1  " + e);
        }
        System.out.println("2");
    }

    static void example02() {
        try {
            System.out.println("0");
            throw new RuntimeException("Непроверяемая ошибка");
        } catch (Exception e) {
            System.out.println("2 " + e);
        }
        System.out.println("3");
    }

    static void example03() {
        try {
            System.out.println("0");
            throw new RuntimeException("ошибка");
        } catch (NullPointerException e) {
            System.out.println("1");
        } catch (RuntimeException e) {
            System.out.println("2");
        } catch (Exception e) {
            System.out.println("3");
        }
        System.out.println("4");
    }

    static void example04() {
        try {
            System.out.println("0");
            throw new RuntimeException("ошибка");
        } catch (NullPointerException e) {
            System.out.println("1");
        } catch (Exception e) {
            System.out.println("2");
        } catch (Error e) {
            System.out.println("3");
        }
        System.out.println("4");
    }

    static void example05() {
        try {
            System.out.println("0");
            throw new RuntimeException("ошибка");
        } catch (NullPointerException e) {
            System.out.println("1");
        } catch (RuntimeException e) {
            System.out.println("Перехвачено: " + e.getMessage());
        }
        System.out.println("2");
    }

    static void example06() {
        try {
            System.out.println("0");
            throw new NullPointerException("ошибка");
        } catch (ArithmeticException e) {
            System.out.println("1");
        } catch (RuntimeException e) {
            System.out.println("3");
        } catch (Exception e) {
            System.out.println("2");
        }
        System.out.println("4");
    }

    static void example07() {
        try {
            try {
                System.out.println("0");
                throw new NullPointerException("ошибка");
            } catch (NullPointerException e) {
                System.out.println("1");
                throw new ArithmeticException();
            }
        } catch (ArithmeticException e) {
            System.out.println("2");
        }
        System.out.println("3");
    }

    static int m08() {
        try {
            System.out.println("0");
            throw new RuntimeException();
        } catch (RuntimeException e) {
            return -1;
        } finally {
            System.out.println("1");
        }
    }

    static void example08() {
        System.out.println(m08());
    }

    static int m09() {
        try {
            System.out.println("0");
            return 55;
        } finally {
            System.out.println("1");
        }
    }

    static void example09() {
        System.out.println(m09());
    }

    static int m10() {
        try {
            System.out.println("0");
            return 15;
        } finally {
            System.out.println("1");
            return 20;
        }
    }

    static void example10() {
        System.out.println(m10());
    }

    static void example11() {
        try {
            System.out.println("0");
            throw new NullPointerException("ошибка");
        } catch (NullPointerException e) {
            System.out.println("1");
        } finally {
            System.out.println("2");
        }
        System.out.println("3");
    }

    static void m12(String str, double chislo) {
        if (str == null) {
            throw new IllegalArgumentException("Строка введена неверно");
        }
        if (chislo > 0.001) {
            throw new IllegalArgumentException("Неверное число");
        }
    }

    static void example12() {
        m12(null, 0.000001);
    }

    static void example13(String[] args) {
        try {
            int l = args.length;
            System.out.println("размер массива= " + l);
            int h = 10 / l;
            args[l + 1] = "10";
        } catch (ArithmeticException e) {
            System.out.println("Деление на ноль");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Индекс не существует");
        }
    }

    static void m14(int x) throws ArithmeticException {
        int h = 10 / x;
    }

    static void example14(String[] args) {
        try {
            int l = args.length;
            System.out.println("размер массива= " + l);
            m14(l);
        } catch (ArithmeticException e) {
            System.out.println("Ошибка: Деление на ноль");
        }
    }

    // ======================== ЧАСТЬ 2: Программы с вводом ========================

    static void program1() {
        Scanner scanner = new Scanner(System.in);

        int size = 0;
        boolean validSize = false;
        while (!validSize) {
            try {
                System.out.print("Введите размер массива: ");
                size = scanner.nextInt();
                if (size <= 0) {
                    System.out.println("Размер должен быть положительным числом.");
                    continue;
                }
                validSize = true;
            } catch (InputMismatchException e) {
                System.out.println("Ошибка: введена нечисловая строка.");
                scanner.next();
            }
        }

        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            boolean validInput = false;
            while (!validInput) {
                try {
                    System.out.print("Элемент [" + i + "]: ");
                    array[i] = scanner.nextInt();
                    validInput = true;
                } catch (InputMismatchException e) {
                    System.out.println("Ошибка: введена нечисловая строка.");
                    scanner.next();
                }
            }
        }

        try {
            int sum = 0;
            int count = 0;
            for (int value : array) {
                if (value > 0) {
                    sum += value;
                    count++;
                }
            }
            if (count == 0) {
                throw new IllegalArgumentException("В массиве нет положительных элементов.");
            }
            double average = (double) sum / count;
            System.out.println("Среднее значение положительных элементов: " + average);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    static void program2() {
        Scanner scanner = new Scanner(System.in);

        int[][] matrix = {
            {1,  2,  3,  4,  5},
            {6,  7,  8,  9,  10},
            {11, 12, 13, 14, 15},
            {16, 17, 18, 19, 20}
        };

        int rows = matrix.length;
        int cols = matrix[0].length;

        System.out.println("Матрица (" + rows + "x" + cols + "):");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.printf("%4d", matrix[i][j]);
            }
            System.out.println();
        }

        int colIndex = -1;
        boolean validInput = false;
        while (!validInput) {
            try {
                System.out.print("Введите номер столбца (1-" + cols + "): ");
                colIndex = scanner.nextInt();
                validInput = true;
            } catch (InputMismatchException e) {
                System.out.println("Ошибка: введена нечисловая строка.");
                scanner.next();
            }
        }

        try {
            if (colIndex < 1 || colIndex > cols) {
                throw new ArrayIndexOutOfBoundsException(
                    "Столбец " + colIndex + " не существует (допустимый диапазон: 1-" + cols + ")"
                );
            }
            System.out.println("Столбец " + colIndex + ":");
            for (int i = 0; i < rows; i++) {
                System.out.println(matrix[i][colIndex - 1]);
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    static void program3() {
        Scanner scanner = new Scanner(System.in);

        int size = 0;
        boolean validSize = false;
        while (!validSize) {
            try {
                System.out.print("Введите размер массива: ");
                size = scanner.nextInt();
                if (size <= 0) {
                    System.out.println("Размер должен быть положительным числом.");
                    continue;
                }
                validSize = true;
            } catch (InputMismatchException e) {
                System.out.println("Ошибка: введена нечисловая строка.");
                scanner.next();
            }
        }

        byte[] array = new byte[size];
        for (int i = 0; i < size; i++) {
            boolean validInput = false;
            while (!validInput) {
                try {
                    System.out.print("Элемент [" + i + "] (от -128 до 127): ");
                    int value = scanner.nextInt();
                    if (value < -128 || value > 127) {
                        throw new IllegalArgumentException(
                            "Значение " + value + " выходит за границы byte (-128..127)"
                        );
                    }
                    array[i] = (byte) value;
                    validInput = true;
                } catch (InputMismatchException e) {
                    System.out.println("Ошибка: введена нечисловая строка.");
                    scanner.next();
                } catch (IllegalArgumentException e) {
                    System.out.println("Ошибка: " + e.getMessage());
                }
            }
        }

        try {
            int sum = 0;
            for (byte b : array) {
                sum += b;
                if (sum > 127 || sum < -128) {
                    throw new ArithmeticException(
                        "Переполнение byte: сумма " + sum + " выходит за границы (-128..127)"
                    );
                }
            }
            System.out.print("Массив: ");
            for (byte b : array) {
                System.out.print(b + " ");
            }
            System.out.println();
            System.out.println("Сумма элементов: " + (byte) sum);
        } catch (ArithmeticException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    // ======================== Главное меню ========================

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n========================================");
            System.out.println("  Лабораторная работа №13");
            System.out.println("  Наследование. Обработка исключений");
            System.out.println("========================================");
            System.out.println("  ЧАСТЬ 1 — Исправленные примеры:");
            System.out.println("   1  - Пример 1");
            System.out.println("   2  - Пример 2");
            System.out.println("   3  - Пример 3");
            System.out.println("   4  - Пример 4");
            System.out.println("   5  - Пример 5");
            System.out.println("   6  - Пример 6");
            System.out.println("   7  - Пример 7");
            System.out.println("   8  - Пример 8");
            System.out.println("   9  - Пример 9");
            System.out.println("  10  - Пример 10");
            System.out.println("  11  - Пример 11");
            System.out.println("  12  - Пример 12");
            System.out.println("  13  - Пример 13");
            System.out.println("  14  - Пример 14");
            System.out.println("  ЧАСТЬ 2 — Интерактивные программы:");
            System.out.println("  15  - Программа 1 (среднее положительных int[])");
            System.out.println("  16  - Программа 2 (столбец матрицы)");
            System.out.println("  17  - Программа 3 (сумма byte[])");
            System.out.println("   0  - Выход");
            System.out.print("Выберите пункт: ");

            try {
                int choice = scanner.nextInt();
                System.out.println();
                switch (choice) {
                    case 1:  example01(); break;
                    case 2:  example02(); break;
                    case 3:  example03(); break;
                    case 4:  example04(); break;
                    case 5:  example05(); break;
                    case 6:  example06(); break;
                    case 7:  example07(); break;
                    case 8:  example08(); break;
                    case 9:  example09(); break;
                    case 10: example10(); break;
                    case 11: example11(); break;
                    case 12:
                        try {
                            example12();
                        } catch (IllegalArgumentException e) {
                            System.out.println("Ошибка: " + e.getMessage());
                        }
                        break;
                    case 13: example13(args); break;
                    case 14: example14(args); break;
                    case 15: program1(); break;
                    case 16: program2(); break;
                    case 17: program3(); break;
                    case 0:  running = false; break;
                    default: System.out.println("Неверный пункт.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Ошибка: введите число.");
                scanner.next();
            }
        }
        scanner.close();
    }
}
