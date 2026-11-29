package threads;

public class MyImplementedThreadCaller {
    public static void main(String[] args) {
        MyImplementedThread thread = new MyImplementedThread();
        Thread t1 = new Thread(thread);
        t1.start();
        System.out.println(Thread.currentThread().getName());
    }
}
