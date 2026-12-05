package threads.demon_thread;


public class MyCustomThread extends Thread{

    @Override
    public void run() {
        for (;  ; ) {
            System.out.println("Running my custom thread..........");
        }
    }

    public static void main(String[] args) {
        MyCustomThread c1 = new MyCustomThread();
        c1.setDaemon(true);
        c1.start();

        System.out.println("Execution ends..........");
    }
}
