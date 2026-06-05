package Day43;

public class Test {
    public static void main(String[] args) throws InterruptedException{
        Print window = new Print(false);

        CharRunnable r1 = new CharRunnable(window);
        NumRunnable r2 = new NumRunnable(window);

        Thread t1 = new Thread(r1);
        Thread t2 = new Thread(r2);

        t1.start();
        t2.start();

        t1.join();
        t2.join();
    }
}
