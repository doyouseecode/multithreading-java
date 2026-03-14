public class Main {
    public static void main(String[] args) throws InterruptedException {
        Thread thread = new Thread(() -> {
            throw new RuntimeException("Intentional Exception");
        });

        thread.setName("Misbehaving thread");

        thread.setUncaughtExceptionHandler((t, exception) -> {
            System.out.println("A critical error happened in thread: " + t.getName() + " with message: " + exception.getMessage());
        } );

        thread.start();
    }

    public static void example1() throws InterruptedException {
        Thread thread = new Thread(() -> {
            System.out.println("We are in thread: " + Thread.currentThread().getName());
            System.out.println("Current thread priority: " + Thread.currentThread().getPriority());
        });

        thread.setName("New Worker Thread");
        thread.setPriority(Thread.MAX_PRIORITY);

        System.out.println("We are in thread: " + Thread.currentThread().getName() +
                " before starting the new thread.");

        thread.start();

        System.out.println("We are in thread: " + Thread.currentThread().getName() +
                " after starting the new thread.");

        Thread.sleep(10000);
    }
}
