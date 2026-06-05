package Day43;

public class NumRunnable implements Runnable{
    Print print;

    public NumRunnable(Print print){
        this.print = print;
    }
    //false驱动
    @Override
    public void run(){
        for(int i = 0 ; i < 5 ; i++){
            print.printNum();
        }
    }
}
