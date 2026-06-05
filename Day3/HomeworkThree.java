package Day3;
import java.util.Scanner;

public class HomeworkThree{
    public static void main(String []args){
    Scanner sc = new Scanner(System.in);
    System.out.println("请输入三位整数");
    int i = sc.nextInt();
    int a = i / 100 % 10;
    int b = i / 10 % 10;
    int c = i % 10;
    System.out.println(a);
    System.out.println(b);
    System.out.println(c);
    System.out.println(a + b + c);
    sc.close();
    }
}