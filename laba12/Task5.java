import java.util.concurrent.*;

public class Task5 {

    // Класс-задача для поиска максимума в подмассиве
    static class MaxFinder implements Callable<Integer> {
        private final int[] array;
        private final int start;
        private final int end;

        MaxFinder(int[] array, int start, int end) {
            this.array = array;
            this.start = start;
            this.end = end;
        }

        @Override
        public Integer call() {
            int max = array[start];
            for (int i = start + 1; i < end; i++) {
                if (array[i] > max) {
                    max = array[i];
                }
            }
            System.out.printf("  Поток %s: ищем максимум в [%d..%d] -> %d%n",
                    Thread.currentThread().getName(), start, end - 1, max);
            return max;
        }
    }

    public static int findMax(int[] array) throws Exception {
        int threadCount = Runtime.getRuntime().availableProcessors();
        System.out.println("Количество потоков (ядер CPU): " + threadCount);

        ExecutorService executor = Executors.newFixedThreadPool(threadCount);

        // Разделяем массив на равные части по количеству потоков
        int chunkSize = array.length / threadCount;
        Future<Integer>[] futures = new Future[threadCount];

        for (int i = 0; i < threadCount; i++) {
            int start = i * chunkSize;
            // Последний поток обрабатывает остаток элементов
            int end = (i == threadCount - 1) ? array.length : start + chunkSize;
            futures[i] = executor.submit(new MaxFinder(array, start, end));
        }

        // Собираем локальные максимумы и находим общий максимум
        int globalMax = futures[0].get();
        for (int i = 1; i < threadCount; i++) {
            int localMax = futures[i].get();
            if (localMax > globalMax) {
                globalMax = localMax;
            }
        }

        executor.shutdown();
        return globalMax;
    }

    public static void main(String[] args) throws Exception {
        // Генерируем тестовый массив
        int[] array = new int[1000];
        java.util.Random random = new java.util.Random();
        for (int i = 0; i < array.length; i++) {
            array[i] = random.nextInt(10000);
        }

        System.out.println("Размер массива: " + array.length);
        int result = findMax(array);
        System.out.println("Максимальный элемент: " + result);

        // Проверка через стандартный метод
        int expected = java.util.Arrays.stream(array).max().getAsInt();
        System.out.println("Проверка (Arrays.stream): " + expected);
        System.out.println("Результат верен: " + (result == expected));
    }
}
