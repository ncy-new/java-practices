package Day4;

import java.util.Scanner;

public class HomeworkChoose {
    public static void main(String []aStrings){
        System.out.println("输入我的酒量");
        Scanner sc = new Scanner(System.in);
        int i = sc.nextInt();
        String reply = "可以可以";
        if(i > 2){
            System.out.println(reply);
        }
        sc.close();

    } 
}
