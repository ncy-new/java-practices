package Day36.Duo;

public class NumAndAlp {
    int num = 1;
    char alp = 'A';
    int flag = 0;
    int myTurn;
    
    public NumAndAlp(){}

    public synchronized void print(){

        for(int i = 0 ; i < 2 ; i++){
                System.out.print(num);
                num++;
            }

        flag++;
        notifyAll();
        
    }

    

}
