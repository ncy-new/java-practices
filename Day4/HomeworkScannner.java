package Day4;
import java.util.Scanner;
public class HomeworkScannner {
    public static void main(String []args){
        System.out.println("请输入整数");
        Scanner input = new Scanner(System.in);
         int firstNumber = input.nextInt();
        System.out.println("请输入整数");
         int secondNumber = input.nextInt();
        System.out.println("请输入整数");
         int thirdNumber = input.nextInt();
          int result1 = (firstNumber < secondNumber ? firstNumber : secondNumber);
          int result2 = (thirdNumber < result1 ? thirdNumber : result1);
    System.out.println(result2);
    input.close();
    }
}
