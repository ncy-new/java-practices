package Day6;
import java.util.Scanner;
public class Division {
    public static void main(String []args){

    Scanner sc = new Scanner(System.in);

    System.out.println("请输入第一个整数");
    int num1 = sc.nextInt();
    System.out.println("请输入第二个整数");
    int num2 = sc.nextInt();

    int numS = (num1 < num2 ? num1 : num2);
    int numL = (num1 > num2 ? num1 : num2);
    int count = 0 ;

    while (numS < numL){
       ++ numS ;
       if (numS % 3 == 0 && numS % 5 == 0){
       ++ count ;
       }
       // System.out.println(numS);
    }
    System.out.println(count);
    sc.close();
    }
}
