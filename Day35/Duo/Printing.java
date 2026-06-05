package Day35.Duo;

public class Printing {
    private int signal;

    public Printing(int signal){
        this.signal = signal;
    }
    
    public synchronized void print(String name, int myTurn){
        
        while(!((signal % 3) == myTurn)){  
            try{
                wait();
            }catch(InterruptedException e){
                e.printStackTrace();
            }
        }
        System.out.println(name);
        signal++ ;
        notifyAll();

    }

}
