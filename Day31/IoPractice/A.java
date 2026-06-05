package Day31.IoPractice;

public class A implements Runnable{

    private Lock lock;
    public A (Lock lock){
        this.lock = lock;
    }

    public void run(){

        synchronized(lock){

            while(lock.signal){
                try{
                    lock.wait();
                }catch(InterruptedException e){}
            }

            System.out.println("A");
            lock.signal = true;
            lock.notify();

        }
    }
}
