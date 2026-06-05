package Day2;
import java.util.Scanner;
//键盘录入
public class Test1 {
    public static void main (String []args){
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入三位数");
        int number = sc.nextInt();
    
        int ge = number % 10;
        int shi = number / 10 % 10;
        int bai = number / 100 % 10;
        System.out.println("个" + ge);
        System.out.println("十" + shi);
        System.out.println("百" + bai);
        sc.close();
    }
}