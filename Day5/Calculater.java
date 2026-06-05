package Day5;
import java.util.Scanner;
public class Calculater {
    public static void main(String []args){
        System.out.println("请输入第一个整数");
        Scanner sc = new Scanner(System.in);
        int num1 = sc.nextInt();

        System.out.println("请输入第二个整数");
        int num2 = sc.nextInt();

        System.out.println("请输入您要进行的运算(1:表示加法,2:表示减法,3:表示乘法,4:表示除法)");
        int way = sc.nextInt();

        switch(way){

            case 1 -> {
                int result = num1 + num2;
                System.out.println(num1 + "+" + num2 + "=" + result);
            }
            case 2 -> {
                int result = num1 - num2;
                System.out.println(num1 + "-" + num2 + "=" + result);
            }
            case 3 -> {
                int result = num1 * num2;
                System.out.println(num1 + "*" + num2 + "=" + result);
            }
            case 4 -> {
                if (num2 == 0){
                    System.out.println("分母不能为0");
                } else {
                int result = num1 / num2;
                System.out.println(num1 + "/" + num2 + "=" + result);
                }
            }

        default -> System.out.println("错误的运算选择");
        }
    sc.close();
    }
}