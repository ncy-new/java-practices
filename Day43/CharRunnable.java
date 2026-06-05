package Day43;

public class CharRunnable implements Runnable{

    Print print;

    public CharRunnable(Print print){
        this.print = print;
    }
    //true驱动
    @Override
    public void run(){
        for(int i = 0; i < 5 ; i++){
            print.printChar();
        }
    }
    
}
