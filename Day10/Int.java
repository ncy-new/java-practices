package Day10;
import java.util.Scanner;
public class Int {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);

        System.out.println("请输入一个整数");

        int num = sc.nextInt();
        int result = counter(num);

        System.out.println(num + "是" + result + "位数字");

        sc.close();
    }

    //计算输入的数字是几位数
    public static int counter(int num){
        int chu = 10 ;
        int count = 1 ;
        if (num / 10 < 1){
            count = 1;
            return count ;
        }else{
            while(num / chu != 0){
                chu = chu * 10;
                count ++;
            }
            return count;
        }
    }
    
}
