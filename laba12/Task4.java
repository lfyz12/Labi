public class Task4 {
    public static void main(String[] args) {
        // Создаем 10 потоков с помощью Runnable
        for (int i = 1; i <= 10; i++) {
            final int threadNumber = i;
            Thread thread = new Thread(() -> {
                System.out.println("Поток " + threadNumber
                        + " | ID: " + Thread.currentThread().getId()
                        + " | Имя: " + Thread.currentThread().getName());
            });
            thread.setName("MyThread-" + threadNumber);
            thread.start();
        }
    }
}
