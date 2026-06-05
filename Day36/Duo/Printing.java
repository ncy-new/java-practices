package Day36.Duo;

public class Printing implements Runnable{
    NumAndAlp naa;
    int flag = 0;
    int myTurn;

    public Printing(NumAndAlp naa){
        this.naa = naa;
    }

    @Override
    public void run(){

        while(!(flag % 2 == myTurn)){

            try{
                wait();
            }catch(InterruptedException e){
                e.getStackTrace();
            }

        }
        naa.print();
    }
    
}
