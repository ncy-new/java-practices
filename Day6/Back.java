package Day6;
import java.util.Scanner;
public class Back {
    public static void main(String []args){ ;
        Scanner sc = new Scanner(System.in);

        System.out.println("请输入一个数字");

        int x = sc.nextInt();
        /*定义一个临时的变量和num作比较
        因为原来的x已经为0 作为循环结束的条件*/
        int temp = x ;
        int num = 0 ;
        while (x != 0){
            int ge = x % 10;
            //个已经利用，且以后不用，所以可以去掉个位数
            x = x / 10 ;
            //把当前获取的数字拼接到最右边
            num = num * 10 + ge ;
        }
    System.out.println(num);
    System.out.println(num == temp);
    sc.close();
    }
}
