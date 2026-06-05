package Day7;

public class Seven {
    public static void main(String []args){
        for(int i = 1 ; i < 100 ; i++){
            if (i % 10 == 7 || i / 10 == 7 || i % 7 == 0){
                System.out.println("过");
                continue;
                //不会执行下面的代码，从新开始
            }
            //个位为7 十位为7 7的倍数
            System.out.println(i);
        
        }
    }
}
