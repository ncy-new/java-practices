package Day42.T2;

public class Counter {
    private int count;

    public Counter(){
        this.count = count;
    }

    public synchronized void add(){
        count++;
        System.out.println(count);
    }

}
