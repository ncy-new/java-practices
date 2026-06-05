package Day35.Duo;

public class Window implements Runnable{
    private Printing p;
    private String name;
    private int myTurn;

    public Window(Printing p, String name, int myTurn){
        this.p = p;
        this.name = name;
        this.myTurn = myTurn;
    }

    @Override
    public void run(){

        for(int i = 0; i < 10; i++){
            p.print(name, myTurn);
        }
    }
}
