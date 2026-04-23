public class runnable {
    public static void main(String[] args){
        EmailSenderTask t1 = new EmailSenderTask("manoj");
        EmailSenderTask t2 = new EmailSenderTask("suresh");

        Thread thread1 = new Thread(t1);
        Thread thread2 = new Thread(t2);

        thread1.start();
        thread2.start();
    }
}
public class EmailSenderTask implements Runnable {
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


/*
“We create a Runnable object that defines the task, then pass it to a Thread object which handles execution. Calling start() creates a new thread and invokes the run() method.”

| Concept  | Meaning           |
| -------- | ----------------- |
| Runnable | Task              |
| Thread   | Execution         |
| start()  | Starts new thread |
| run()    | Task logic        |


*/