package Day4;

import java.util.Scanner;

public class Shopping {
    public static void main(String []args){
        System.out.println("会员(1) or 顾客(0)?");
        Scanner input = new Scanner(System.in);
        int people = input.nextInt();

        if (people == 0){
        System.out.println("请输入购物金额");
            double money = input.nextInt();
            if (money < 100){
                System.out.println(money);
            } else {
                System.out.println(money * 0.9);
            }
        } else if (people == 1){
        System.out.println("请输入购物金额");
            double money = input.nextInt();
            if (money < 200){
                System.out.println(money * 0.8);
            } else {
                System.out.println(money * 0.75);
            }
        } else {
        System.out.println("请重新输入");
        } 
        input.close();
    }
}
