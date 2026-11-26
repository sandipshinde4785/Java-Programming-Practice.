import java.lang.Runnable;
class MyTask implements Runnable {

    @Override
    public void run() {
        System.out.println("Thread is running");
    }
}

public class threading1 {
    public static void main(String[] args) {

        MyTask obj = new MyTask();

        Thread t = new Thread(obj);

        t.start();
    }
}