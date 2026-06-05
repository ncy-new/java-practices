package Day4;
import java.util.Scanner;
public class HomeworkPay {
    public static void main(String []args){
    Scanner sc = new Scanner(System.in);
    System.out.println("应该支付600 输入实际支付的钱");
    int pay = sc.nextInt();
    if(pay >= 600){
        System.out.println("付款成功");
    } else{
        System.out.println("付款失败");
    }
    sc.close();
    }
}
