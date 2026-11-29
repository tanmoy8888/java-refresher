package threads;

public class MyExtendedThread extends Thread{
    public static void main(String[] args) {
        System.out.println("Name of current thread is :: "+Thread.currentThread().getName());
        MyExtendedThread thread = new MyExtendedThread();
       thread.start();
        //thread.run();
    }

    @Override
    public void run() {
        System.out.println("Name of current thread is :: "+Thread.currentThread().getName());
        System.out.println("This is my customized thread.....");
    }
}
