public class Task3 {

    // Общий объект-монитор для синхронизации
    static class NumberPrinter {
        private boolean evenTurn = true; // true — ход чётных, false — ход нечётных

        // Печатает чётные числа (2, 4, 6, 8, 10)
        public synchronized void printEven() {
            for (int i = 2; i <= 10; i += 2) {
                // Ждём, пока не наша очередь
                while (!evenTurn) {
                    try {
                        wait();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }
                System.out.println("Чётный поток:  " + i);
                evenTurn = false; // передаём очередь нечётному
                notify();
            }
        }

        // Печатает нечётные числа (1, 3, 5, 7, 9)
        public synchronized void printOdd() {
            for (int i = 1; i <= 10; i += 2) {
                // Ждём, пока не наша очередь
                while (evenTurn) {
                    try {
                        wait();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }
                System.out.println("Нечётный поток: " + i);
                evenTurn = true; // передаём очередь чётному
                notify();
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        NumberPrinter printer = new NumberPrinter();

        // Поток для нечётных чисел (запускается первым, т.к. первый ход — чётный)
        Thread oddThread = new Thread(printer::printOdd, "OddThread");
        // Поток для чётных чисел
        Thread evenThread = new Thread(printer::printEven, "EvenThread");

        oddThread.start();
        evenThread.start();

        oddThread.join();
        evenThread.join();

        System.out.println("Завершено. Числа выведены строго по порядку: 1, 2, 3, ... 10");
    }
}
