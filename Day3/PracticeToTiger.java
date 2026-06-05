package Day3;
import java.util.Scanner;

public class PracticeToTiger {
    public static void main(String []args){
    Scanner sc = new Scanner(System.in);
    System.out.println("输入老虎a的体重");
    int a = sc.nextInt();
    System.out.println("输入老虎b的体重");
    int b = sc.nextInt();
    String comparison = a == b ? "相同" : "不同" ;
    System.out.println(comparison);
    sc.close();
    }
}
