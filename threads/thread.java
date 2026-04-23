public class thread {
    public static void main(String[] args) {
        ReportGeneratorThread t1 = new ReportGeneratorThread("Sales");
        ReportGeneratorThread t2 = new ReportGeneratorThread("Finance");

        t1.start();
        t2.start();
    }
}

public class ReportGeneratorThread extends Thread {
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

/*start() → creates new thread → calls run()
Thread class already has a run() method
We override it to define our own logic*/