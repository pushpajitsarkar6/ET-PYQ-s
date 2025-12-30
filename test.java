class Pattern implements Runnable {

    // KEY FIX: volatile guarantees visibility across threads
    private volatile boolean stopRequested = false;

    String[] pattern = {"One", "Two", "Three", "Four", "Five"};
    int index = 0;

    public void run() {
        while (!stopRequested) {
            System.out.print(pattern[index] + " ");
            index = (index + 1) % pattern.length;
        }
    }

    public void setStop(boolean stop) {
        stopRequested = stop;
    }
}

Integer 

public class test {
    public static void main(String[] args) throws InterruptedException {

        Pattern p = new Pattern();
        Thread t1 = new Thread(p);

        t1.start();

        // Let the thread run for a short time
        Thread.sleep(50);

        // Safely signal stop
        p.setStop(true);

        // Wait for thread to finish
        // t1.join();
    }
}
