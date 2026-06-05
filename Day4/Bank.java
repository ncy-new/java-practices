package Day4;
import java.util.Scanner;
public class Bank {
    public static void main(String []args){
        System.out.println("请输入金额(1000起存)");
        Scanner input = new Scanner(System.in);
        int money = input.nextInt();
        if (money >= 1000){
            System.out.println("请选择存期(一年、两年、三年、五年)");
            int time = input.nextInt();
            if (time == 1){
                System.out.println("你的本息总额为" + (money + money * 0.0225 * 1));
            } else if (time == 2){
                System.out.println("你的本息总额为" + (money + money * 0.027 * 2));
            } else if (time == 3){
                System.out.println("你的本息总额为" + (money + money * 0.0325 * 3));
            } else if (time == 5){
                System.out.println("你的本息总额为" + (money + money * 0.036 * 5));
            } else {
                System.out.println("没有这个存款时间");
            }

        } else {
            System.out.println("至少存储1000元");
        }
    input.close();
    }
}

