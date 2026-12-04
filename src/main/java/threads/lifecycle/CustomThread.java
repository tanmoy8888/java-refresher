package threads.lifecycle;

public class CustomThread extends Thread{

    @Override
    public void run() {
        System.out.println("Inside run");
    }

    public static void main(String[] args) {
       CustomThread c1 = new CustomThread();
       System.out.println(c1.getState());
       c1.start();
        System.out.println("Custom "+c1.getState());
       System.out.println("Main :: "+Thread.currentThread().getState());


    }
}
