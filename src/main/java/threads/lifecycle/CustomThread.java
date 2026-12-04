package threads.lifecycle;

public class CustomThread extends Thread{

    @Override
    public void run() {
        System.out.println("Inside run");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("End of execution");
    }

    public static void main(String[] args) throws InterruptedException {
       CustomThread c1 = new CustomThread();
       System.out.println(c1.getState());
       c1.start();
        System.out.println("Custom "+c1.getState());
        Thread.sleep(200);
        System.out.println("Main :: "+Thread.currentThread().getState());
        c1.join();
        System.out.println("Custom "+c1.getState());



    }
}
