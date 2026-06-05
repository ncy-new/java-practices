package Day35.Duo;

public class Test {
    public static void main(String[] args) {
        Printing p = new Printing(0);

        Window w1 = new Window(p, "A", 0);
        Window w2 = new Window(p, "B", 1);
        Window w3 = new Window(p, "C", 2);

        Thread t1 = new Thread(w1);
        Thread t2 = new Thread(w2);
        Thread t3 = new Thread(w3);

        t1.start();
        t2.start();
        t3.start();
        
    }
}
