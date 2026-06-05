package Day37;

public class Print {
    public static void main(String[] args) {
        int i = 1 ;
        for(int a = 0 ; a < 100 ; a++){
            if((i % 3 == 0) && !(i % 5 ==0)){
                System.out.println(i);
            }
            i++;
        }
    }
}
