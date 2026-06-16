public class Task2 {
    public static void main(String[] args) throws InterruptedException {
        // Поток выводит числа от 1 до 10 с задержкой в 1 секунду
        Thread counter = new Thread(() -> {
            for (int i = 1; i <= 10; i++) {
                System.out.println(i);
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        });

        counter.start();
        counter.join();

        System.out.println("Готово.");
    }
}
