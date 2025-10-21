class MyThread extends Thread {
    // Constructor to set custom thread name
    MyThread(String name) {
        super(name);
    }

    // Define what each thread does
    public void run() {
        System.out.println("Thread is running: " + Thread.currentThread().getName());
        try {
            Thread.sleep(1000); // simulate work
        } catch (InterruptedException e) {
            System.out.println("Thread interrupted: " + getName());
        }
        System.out.println("Thread finished: " + getName());
    }
}

public class ThreadNaming {
    public static void main(String[] args) {
        // Create threads with custom names
        MyThread t1 = new MyThread("Worker-1");
        MyThread t2 = new MyThread("Worker-2");
        MyThread t3 = new MyThread("Worker-3");

        // Start threads
        t1.start();
        t2.start();
        t3.start();
    }
}