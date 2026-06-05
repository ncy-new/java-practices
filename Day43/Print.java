package Day43;

public class Print {
    private boolean signal;
    int num = 1;
    char c = 'A';

    public Print(boolean signal){
        this.signal = signal;
    }

    //char true num false

    public synchronized void printNum(){

        while(signal != false){
            try{
                wait();
            }catch(InterruptedException e){
                e.printStackTrace();
            }
        }

        System.out.print(num);
        num++;
        signal = true;
        notifyAll();
    }

    public synchronized void printChar(){

        while(signal != true){
            try{
                wait();
            }catch(InterruptedException e){
                e.printStackTrace();
            }
        }

        System.out.print(c);
        c++;
        signal = false;
        notifyAll();
    }
}
