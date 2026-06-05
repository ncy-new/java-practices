package Day2;
public class TestLogic1 {
    public static void main(String []args){
        int a = 10;
        int b = 10;
        boolean result = ++a < 5 && ++b < 5 ;
        System.out.println(result);
        System.out.println(a);
        System.out.println(b);
        // a = 11 ; b = 10
    }

}
