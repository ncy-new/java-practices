package Day37;

public class Zhi {
    public static void main(String[] args){
        int num = 7 ;
        for(int i = 2 ; i < num ; i++){
            if(num % i == 0){
                System.out.println(num + "不是质数");
                break;
            }else if(i == num - 1){
                System.out.println(num + "是质数");
            }
        }
        
    }
    
}
