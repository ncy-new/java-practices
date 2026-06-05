package Day24HW15.T1;

public class Round extends GetSC{

    int pi ;
    int r ;

    public Round(int pi , int r){
        this.pi = pi ;
        this.r = r ;
    }

    public int getC(){
        int c = 2 * pi * r ;
        return c ;
    }

    public int getS(){
        int s = pi * r * r ;
        return s ;
    }
}
