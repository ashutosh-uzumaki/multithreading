package day_1;

public class Wallet {
    public synchronized void withdraw(){
        System.out.println(Thread.currentThread().getName()+" has acquired the lock!");

        try{
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
