package Day6;
import java.util.Scanner;
public class Calculation {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        
        System.out.println("请输入整数1");
        int num1 = sc.nextInt();

        System.out.println("请输入整数2");
        int num2 = sc.nextInt();

        int numS = (num1 < num2 ? num1 : num2);
        int numL = (num1 > num2 ? num1 : num2);
        //比较
        int cha = 0;
        int sum = 0;
        while(cha < numL){
            cha = numS++ ;
            //System.out.println(cha);
            sum = sum + cha ;
        }
        System.out.println(sum);
        sc.close();
    }
}
