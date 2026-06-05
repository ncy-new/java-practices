package Day9;
import java.util.Scanner;
public class GetLineUpRESET{
    public static void main(String []args){
       /*
        1 在主方法中通过键盘录入三个整数。
        2 定义一个方法，方法接收三个整数变量，
        3 在方法中从大到小依次打印三个变量。

        结果需要是：
        请输入第一个整数：10
        请输入第二个整数：30
        请输入第三个整数：20
        从大到小的顺序是： 30 20 10 */

        Scanner sc = new Scanner(System.in);

        System.out.println("请输入第一个整数");
        int num1 = sc.nextInt();

        System.out.println("请输入第二个整数");
        int num2 = sc.nextInt();

        System.out.println("请输入第三个整数");
        int num3 = sc.nextInt();

        //取最大值和最小值

        int max = getMax(num1, num2, num3);
        int min = getMin(num1, num2, num3);
        int mid = (num1 + num2 + num3) - max - min;

        System.out.println(max + " " + mid + " " + min);

        sc.close();

    }
    public static int getMax(int num1 ,int num2 ,int num3 ){
        int temp = (num1 > num2 ? num1 : num2);
        int max = (temp > num3 ? temp : num3);
        return max;
    }
    public static int getMin(int num1 ,int num2 ,int num3 ){
        int temp = (num1 < num2 ? num1 : num2);
        int min = (temp < num3 ? temp : num3);
        return min;
    }
}
