public class DeadlockDemo {

    private final Object lockA = new Object();
    private final Object lockB = new Object();

    public void methodOne() {
        synchronized (lockA) {
            System.out.println(Thread.currentThread().getName() + " locked A");

            try { Thread.sleep(100); } catch (Exception e) {}

            System.out.println(Thread.currentThread().getName() + " waiting for B");

            synchronized (lockB) {
                System.out.println(Thread.currentThread().getName() + " locked B");
            }
        }
    }

    public void methodTwo() {
        synchronized (lockB) {
            System.out.println(Thread.currentThread().getName() + " locked B");

            try { Thread.sleep(100); } catch (Exception e) {}

            System.out.println(Thread.currentThread().getName() + " waiting for A");

            synchronized (lockA) {
                System.out.println(Thread.currentThread().getName() + " locked A");
            }
        }
    }

    public static void main(String[] args) {

        DeadlockDemo obj = new DeadlockDemo();

        Thread t1 = new Thread(() -> obj.methodOne(), "Thread-1");
        Thread t2 = new Thread(() -> obj.methodTwo(), "Thread-2");

        t1.start();
        t2.start();
    }
}

/* 
// ❌ Classic Deadlock scenario
public class DeadlockDemo {
    private final Object lockA = new Object();
    private final Object lockB = new Object();

    public void methodOne() {
        synchronized (lockA) {                          // Thread 1 holds A
            System.out.println("Thread 1: holding A, waiting for B");
            synchronized (lockB) {                      // Thread 1 waits for B
                System.out.println("Thread 1: holding A and B");
            }
        }
    }

    public void methodTwo() {
        synchronized (lockB) {                          // Thread 2 holds B
            System.out.println("Thread 2: holding B, waiting for A");
            synchronized (lockA) {                      // Thread 2 waits for A
                System.out.println("Thread 2: holding B and A");
            }
        }
    }
    // Result: Thread 1 waits for B (held by Thread 2)
    //         Thread 2 waits for A (held by Thread 1)
    //         💀 DEADLOCK — both wait forever
}
*/