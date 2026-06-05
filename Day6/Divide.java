package Day6;
import java.util.Scanner;
public class Divide {
    public static void main(String []args){
    Scanner sc = new Scanner(System.in);

    System.out.println("请输入被除数");
    int dividend = sc.nextInt();
    System.out.println("请输入除数");
    int divisor = sc.nextInt();

    int temp = dividend ;
    int count = 0 ;

    //求余数
    while (temp >= divisor){
        temp = temp - divisor ;
        ++ count ;
    }
    System.out.println("余数是" + temp);
    //求商
    System.out.println("商是" + count);
    sc.close();

    }
}
