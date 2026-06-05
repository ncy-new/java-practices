package Day3;
import java.util.Scanner;

public class Homework666 {
    public static void main(String []agrs){
        System.out.println("请输入一个整数");
        Scanner sc = new Scanner(System.in);
        int i = sc.nextInt();
        System.out.println("请输入第二个整数");
        int e = sc.nextInt();
        boolean result = i == 6 || e == 6 || (i + e) % 6 == 0;
        System.out.println(result);
        sc.close();
    }
}
