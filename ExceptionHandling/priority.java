public class priority {
    public static void main(String[] args) {
        Thread t1 = new Thread(() -> {
            System.out.println("Task is running");
        });

        t1.setPriority(Thread.MAX_PRIORITY);

        System.out.println(t1.getPriority());
        t1.run();
		thread.sleep(1000);
        t1.start();
    }
	
}