package Day36.Duo;

public class Test {
    public static void main(String[] args) {
        NumAndAlp naa = new NumAndAlp();

        Printing p1 = new Printing(naa);
        Printing p2 = new Printing(naa);

        Thread t1 = new Thread(p1);
        Thread t2 = new Thread(p2);

        t1.start();
        t2.start();
        
    }
}
