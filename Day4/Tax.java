package Day4;
import java.util.Scanner;
public class Tax {
    public static void main(String []args){
        System.out.println("请输入工资");
        Scanner sc = new Scanner(System.in);
        double salary = sc.nextInt();
        double money = salary - salary * 0.1 ;
        double money2 = money - 5000 ;
        //money：个税部分 不足5000，不交税；
        /* 5000及以上：1.对比 2.计算

        money = salary - salary * 0.1 ；
        税后工资 = money - 交税金额 ；

        if money 和 区间上限 作比较，分类讨论
        每个阶段的交税金额 = money - 区间下限 */
        if (money <= 5000){
            System.out.println("交税:" + "0" + " " + "税后工资:" + money );
        } else {      
            double tax = 0 ;
            
                if (money2 > 80000) {
                double step1 = 3000 * 0.03 ;
                double step2 = 9000 * 0.1 ;
                double step3 = 13000 * 0.2 ;
                double step4 = 10000 * 0.25 ;
                double step5 = 20000 * 0.3 ;
                double step6 = 25000 * 0.35 ;
                double step7 = (money2 - 80000)* 0.45 ;
                tax = step1 + step2 + step3 + step4 + step5 + step6 + step7;
            } else if (money2 <= 80000 && money2 > 55000) {
                double step1 = 3000 * 0.03 ;
                double step2 = 9000 * 0.1 ;
                double step3 = 13000 * 0.2 ;
                double step4 = 10000 * 0.25 ;
                double step5 = 20000 * 0.3 ;
                double step6 = (money2 - 55000) * 0.35 ;
                tax = step1 + step2 + step3 + step4 + step5 + step6 ;

            } else if (money2 <= 55000 && money2 > 35000) {
                double step1 = 3000 * 0.03 ;
                double step2 = 9000 * 0.1 ;
                double step3 = 13000 * 0.2 ;
                double step4 = 10000 * 0.25 ;
                double step5 = (money2 - 35000) * 0.3 ;
                tax = step1 + step2 + step3 + step4 + step5 ;
  
            } else if (money2 <= 35000 && money2 > 25000) {
                double step1 = 3000 * 0.03 ;
                double step2 = 9000 * 0.1 ;
                double step3 = 13000 * 0.2 ;
                double step4 = (money2 - 25000) * 0.25 ;
                tax = step1 + step2 + step3 + step4 ;
             
            } else if (money2 <= 25000 && money2 > 12000) {
                double step1 = 3000 * 0.03 ;
                double step2 = 9000 * 0.1 ;
                double step3 = (money2 - 12000) * 0.2 ;
                tax = step1 + step2 + step3 ;
              
            } else if (money2 <= 12000 && money2 > 3000) {
                double step1 = 3000 * 0.03 ;
                double step2 = (money2 - 3000) * 0.1 ;
                tax = step1 + step2 ;
               
            } else {
                tax = money2 * 0.03 ;
            }
            System.out.println("交税：" + tax + " " + "税后工资:" + (money2 - tax));
        }
        sc.close();
    }
}
