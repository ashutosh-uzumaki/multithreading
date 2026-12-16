package day_1;

public class JoinDemo {
    public static void main(String[] args) throws InterruptedException {
        Thread t = new Thread(() ->{
            try{
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            System.out.println("Worker thread execution completed");
        }, "worker thread");

        t.start();
        Thread.sleep(500);
        System.out.println("Worker state: "+t.getState());

        System.out.println("Thread Before Join");

        t.join();

        System.out.println("Thread After Join");
        System.out.println("Worker state: "+t.getState());

    }
}
