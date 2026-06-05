package Day27;

import java.util.Scanner;
import java.util.regex.Pattern;

public class ZhengZe {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("请输入邮箱");

        String input = sc.nextLine();

        String regex = "^[0-9a-zA-Z_]+@[0-9a-zA-z]+\\.(com|cn|net)$";

        boolean isMatch = Pattern.matches(regex,input);

        System.out.println("邮箱格式是否正确" + isMatch);

        sc.close();

        
    }
    
}
