import java.util.concurrent.*;

public class Task6 {

    // Класс-задача для суммирования подмассива
    static class SumCalculator implements Callable<Long> {
        private final int[] array;
        private final int start;
        private final int end;

        SumCalculator(int[] array, int start, int end) {
            this.array = array;
            this.start = start;
            this.end = end;
        }

        @Override
        public Long call() {
            long sum = 0;
            for (int i = start; i < end; i++) {
                sum += array[i];
            }
            System.out.printf("  Поток %s: сумма [%d..%d] -> %d%n",
                    Thread.currentThread().getName(), start, end - 1, sum);
            return sum;
        }
    }

    public static long sumArray(int[] array) throws Exception {
        int threadCount = Runtime.getRuntime().availableProcessors();
        System.out.println("Количество потоков (ядер CPU): " + threadCount);

        ExecutorService executor = Executors.newFixedThreadPool(threadCount);

        // Разделяем массив на равные части по количеству потоков
        int chunkSize = array.length / threadCount;
        Future<Long>[] futures = new Future[threadCount];

        for (int i = 0; i < threadCount; i++) {
            int start = i * chunkSize;
            // Последний поток обрабатывает остаток элементов
            int end = (i == threadCount - 1) ? array.length : start + chunkSize;
            futures[i] = executor.submit(new SumCalculator(array, start, end));
        }

        // Собираем суммы из всех потоков
        long totalSum = 0;
        for (int i = 0; i < threadCount; i++) {
            totalSum += futures[i].get();
        }

        executor.shutdown();
        return totalSum;
    }

    public static void main(String[] args) throws Exception {
        // Генерируем тестовый массив
        int[] array = new int[1000];
        java.util.Random random = new java.util.Random();
        for (int i = 0; i < array.length; i++) {
            array[i] = random.nextInt(100);
        }

        System.out.println("Размер массива: " + array.length);
        long result = sumArray(array);
        System.out.println("Сумма элементов: " + result);

        // Проверка через стандартный метод
        long expected = java.util.Arrays.stream(array).sum();
        System.out.println("Проверка (Arrays.stream): " + expected);
        System.out.println("Результат верен: " + (result == expected));
    }
}
