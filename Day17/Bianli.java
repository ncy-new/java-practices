package Day17;
import java.util.Scanner;
public class Bianli {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("请输入字符串");
        String outline = sc.nextLine();

        for(int i = 0 ; i < outline.length(); i++){

            System.out.println(outline.charAt(i));

        }

        sc.close();
    }
    
}
