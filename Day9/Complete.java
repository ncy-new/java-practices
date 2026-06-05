package Day9;

import java.util.Scanner;
public class Complete {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);

        System.out.println("请输入一个数");

        double num = sc.nextDouble();

        System.out.println("绝对值为 " + complete(num,num));

        sc.close();
    }

    public static double complete(double num, double result){
        if (num < 0){
            result = num* (-1);
        } else {
            result = num;
        }
        return result;
    }
    
}
