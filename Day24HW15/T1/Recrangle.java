package Day24HW15.T1;

public class Recrangle extends GetSC{

    int length ;
    int width ;

    public Recrangle(int length , int width){
        this.length = length ;
        this.width = width ;
    }

    public int getC(){
        int c = (length + width)* 2 ;
        return c ;
    }

    public int getS(){
        int s = length * width ;
        return s ;
    }
}
