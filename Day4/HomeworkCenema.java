package Day4;
import java.util.Scanner;
public class HomeworkCenema {
    public static void main(String []args){
        System.out.println("输入座位号1~100");
        Scanner sc = new Scanner(System.in);
        int ticket = sc.nextInt();
            if (ticket >= 0 && ticket <= 100 && ticket % 2 == 1){
                System.out.println("坐左边");
            } else if (ticket >= 0 && ticket <= 100 && ticket % 2 == 0){
                System.out.println("坐右边");
            } else{
                System.out.println("请输入1~100");
            }
         sc.close();
    }
}
