package Day6;
import java.util.Scanner;
public class AgianBack {
   public static void main(String []args){
    Scanner sc = new Scanner (System.in);
    System.out.println("请输入整数");
    int x = sc.nextInt();
    int temp = x ;
    int num = 0 ;
    while(x != 0){
        int ge = x % 10;

        num = num * 10 + ge ;
        //把数字都倒过来

        x = x / 10 ;
    }
    System.out.println(num);
    System.out.println(num == temp);
    sc.close();
   }
}
