import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Task1 {
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("HH:mm:ss.SSS");

    public static void main(String[] args) throws InterruptedException {
        // Поток, который каждую секунду печатает имя и текущее время
        Thread printer1 = new Thread(() -> {
            while (!Thread.currentThread().isInterrupted()) {
                System.out.println("Поток: " + Thread.currentThread().getName()
                        + " | Время: " + LocalTime.now().format(FMT));
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }, "Worker-1");

        Thread printer2 = new Thread(() -> {
            while (!Thread.currentThread().isInterrupted()) {
                System.out.println("Поток: " + Thread.currentThread().getName()
                        + " | Время: " + LocalTime.now().format(FMT));
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }, "Worker-2");

        // Запускаем оба потока
        printer1.start();
        printer2.start();

        // Ждём 10 секунд, затем останавливаем оба потока
        Thread.sleep(10000);
        printer1.interrupt();
        printer2.interrupt();
        printer1.join();
        printer2.join();

        System.out.println("Завершено.");
    }
}
