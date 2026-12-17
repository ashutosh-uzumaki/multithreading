package day_1;


public class WaitNotifyDemo {

    private static final Object lock = new Object();

    static class WaitingTask implements Runnable {

        private final String name;

        WaitingTask(String name) {
            this.name = name;
        }

        @Override
        public void run() {
            synchronized (lock) {
                try {
                    System.out.println(name + " is waiting...");

                    lock.wait();

                    System.out.println(name + " acquired the lock after notification!");

                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {

        Thread t1 = new Thread(new WaitingTask("Thread-A"));
        Thread t2 = new Thread(new WaitingTask("Thread-B"));
        Thread t3 = new Thread(new WaitingTask("Thread-C"));

        t1.start();
        t2.start();
        t3.start();

        // Give all three threads time to enter wait()
        Thread.sleep(1000);

        synchronized (lock) {
            System.out.println("\nNotifier: Calling notifyAll()");
            lock.notify();

            System.out.println("Notifier: Still holding the lock!");
        }

        t1.join();
        t2.join();
        t3.join();

        System.out.println("\nMain thread completed.");
    }
}

