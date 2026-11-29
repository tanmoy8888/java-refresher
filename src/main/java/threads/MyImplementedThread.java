package threads;

public class MyImplementedThread implements Runnable{
    @Override
    public void run() {
        System.out.println("This is my customized implemented thread.............");
        System.out.println(Thread.currentThread().getName());
    }
}
