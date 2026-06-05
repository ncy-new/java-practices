package Day2;
import java.util.Scanner;

public class Logic2 {
    public static void main(String []args){
    Scanner sc = new Scanner(System.in);
    System.out.println("请输入整数");
    int a = sc.nextInt();
    System.out.println("请再输入第二个整数");
    int b = sc.nextInt();
    boolean result = a == 6 || b == 6 || (a + b) % 6 == 0;
    //注意：=是赋值，==是等于
    System.out.println(result);
    sc.close();
    }
}
