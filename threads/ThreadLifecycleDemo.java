public class ThreadLifecycleDemo {
    public static void main(String[] args) throws InterruptedException {

        Thread worker = new Thread(() -> {
            try {
                System.out.println("Worker running...");
                Thread.sleep(2000); // → TIMED_WAITING
                System.out.println("Worker done.");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Worker interrupted!");
            }
        });

        System.out.println("State after creation: " + worker.getState()); // NEW

        worker.start();
        System.out.println("State after start: " + worker.getState());    // RUNNABLE

        Thread.sleep(500);
        System.out.println("State while sleeping: " + worker.getState()); // TIMED_WAITING

        worker.join(); // Main thread waits for worker to finish
        System.out.println("State after finish: " + worker.getState());   // TERMINATED
    }
}