package Day42.T1;

public class MyRunnable implements Runnable{
    @Override
    public void run(){
        for(char i = 'A'; i <= 'E' ; i++){
            System.out.print(i);
        }
    }
}
