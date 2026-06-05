package Day11H7;

import java.util.Scanner;

public class Test1 {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);

        System.out.println("请输入机票原价");
        double price = sc.nextDouble();

        System.out.println("请输入月份");
        double month = sc.nextInt();

        System.out.println("经济舱1还是头等舱2");
        double seat = sc.nextInt();

        double result = compute(price, month, seat);
        System.out.println("机票的折扣价为" + result);

        sc.close();
    }
    public static double compute(double price,double month,double seat){
        double outcome;
        if(month >= 5 && month <= 10){
            if(seat == 1){
                outcome = price * 0.9 ;
            }else{
                outcome = price * 8.5 ;
            }
        }else{
            if(seat == 1){
                outcome = price * 0.7 ;
            }else{
                outcome = price * 0.65 ;
            }
        }
        return outcome;
    }
    //也可以先在主方法区分月份，之后再调用方法
}
