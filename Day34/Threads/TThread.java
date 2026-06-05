package Day34.Threads;

public class TThread implements Runnable{
    private Ticket ticket;

    public TThread(){}

    public TThread(Ticket ticket){
        this.ticket = ticket;
    }

    @Override
    public void run(){

        while(true){
            ticket.sell();
            
            if(Thread.currentThread().isInterrupted()){
                break;
            }
        }

        try{
            Thread.sleep(100);
        }catch(InterruptedException e){
            e.printStackTrace();
        }
        
        
    }
}
