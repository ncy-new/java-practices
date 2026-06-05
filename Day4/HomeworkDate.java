package Day4;
import java.util.Scanner;
public class HomeworkDate {
    public static void main(String []args){
    Scanner sc = new Scanner(System.in);
    System.out.println("输入自己时髦度(0~10)");
    int a = sc.nextInt();
    System.out.println("输入对象时髦度");
    int b = sc.nextInt();
    boolean date = a > b ;
    System.out.println(date);
    sc.close();
    }
    
}
