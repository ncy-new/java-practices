package Day31.IoPractice;

public class B implements Runnable{
    private Lock lock;
        public B(Lock lock){
            this.lock = lock;
        }

    public void run(){

        synchronized(lock){
            while(!lock.signal){
                try{
                    lock.wait();
                }catch(InterruptedException e){}
                
            }
            System.out.println("B");
                lock.signal = false;
                lock.notify();
        

            
        
        }
        
    }
}
