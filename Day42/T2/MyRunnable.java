package Day42.T2;

public class MyRunnable implements Runnable {
    Counter counter;

    public MyRunnable(Counter counter){
        this.counter = counter;
    }

    @Override
    public void run(){
        for(int i = 0; i < 10; i++){
            counter.add();
        }
    }
}
