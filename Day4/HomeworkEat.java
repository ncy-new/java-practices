package Day4;
import java.util.Scanner;

public class HomeworkEat {
    public static void main(String []args){
        System.out.println("输入身上的钱");
        Scanner sc = new Scanner(System.in);
        int money = sc.nextInt();
        if (money >= 100){
            System.out.println("吃网红餐厅");
        } else {
            System.out.println("沙县小吃");
        }
        sc.close();
    }

}
