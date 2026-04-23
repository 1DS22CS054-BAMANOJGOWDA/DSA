import java.util.concurrent.*;

// WAY 1
class ReportGeneratorThread extends Thread {
    private final String reportType;

    public ReportGeneratorThread(String reportType) {
        this.reportType = reportType;
    }

    @Override
    public void run() {
        System.out.println("Generating " + reportType +
                " report on thread: " + Thread.currentThread().getName());
    }
}

// WAY 2
class EmailSenderTask implements Runnable {
    private final String recipient;

    public EmailSenderTask(String recipient) {
        this.recipient = recipient;
    }

    @Override
    public void run() {
        System.out.println("Sending email to: " + recipient +
                " | Thread: " + Thread.currentThread().getName());
    }
}

// WAY 3
class PriceCalculatorTask implements Callable<Double> {
    private final Long productId;

    public PriceCalculatorTask(Long productId) {
        this.productId = productId;
    }

    @Override
    public Double call() throws Exception {
        Thread.sleep(100);
        return productId * 99.99;
    }
}

// MAIN CLASS
public class ThreadCreationDemo {
    public static void main(String[] args) throws Exception {

        // Way 1
        ReportGeneratorThread t1 = new ReportGeneratorThread("Sales");
        t1.start();

        // Way 2
        Thread t2 = new Thread(new EmailSenderTask("alice@test.com"));
        t2.start();

        // Way 3
        ExecutorService executor = Executors.newSingleThreadExecutor();
        Future<Double> futurePrice = executor.submit(new PriceCalculatorTask(42L));

        System.out.println("Doing other work while price calculates...");
        Double price = futurePrice.get(); // waits
        System.out.println("Calculated price: " + price);

        executor.shutdown();

        // Way 4
        Thread t4 = new Thread(() ->
                System.out.println("Lambda thread: " + Thread.currentThread().getName())
        );
        t4.start();
    }
}