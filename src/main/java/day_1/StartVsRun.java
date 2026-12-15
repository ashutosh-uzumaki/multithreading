package day_1;

public class StartVsRun {
    public static void main(String[] args) {
        Thread t = new Thread(() -> {
            System.out.println(Thread.currentThread().getName());
        });

        t.run();
        t.start();
    }
}
