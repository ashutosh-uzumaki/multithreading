package day_1;

public class BlockedDemo {
    public static void main(String[] args) throws InterruptedException{
        Wallet wallet = new Wallet();

        Thread t = new Thread(wallet::withdraw, "Thread-A");
        Thread t1 = new Thread(wallet::withdraw, "Thread-B");

        t1.start();
        Thread.sleep(500);

        t.start();
        Thread.sleep(500);

        System.out.println("Thread A state: "+t.getState());
        System.out.println("Thread B state: "+t1.getState());
    }
}
