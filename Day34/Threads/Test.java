package Day34.Threads;

public class Test {
    public static void main(String[] args) {

        Ticket ticket = new Ticket();

        TThread tt = new TThread(ticket);

        Thread t1 = new Thread(tt);
        Thread t2 = new Thread(tt);
        Thread t3 = new Thread(tt);

        t1.start();
        t2.start();
        t3.start();
    }
}
