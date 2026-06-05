package Day4;
import java.util.Scanner;
public class HomeworkPresent {
    public static void main(String []args){
        System.out.println("小明的分数0~100");
        Scanner sc = new Scanner(System.in);
        int grade = sc.nextInt();

            if (grade <=100 && grade >= 95){
                System.out.println("自行车");

            } else if (grade <=94 && grade >= 90){
                System.out.println("游乐园");

            } else if (grade <=89 && grade >= 80){
                System.out.println("变形金刚");
            } else {
                System.out.println("挨打");
            }
    sc.close();
    }
}