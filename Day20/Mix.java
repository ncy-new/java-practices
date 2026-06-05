package Day20;
import java.util.Scanner;
import java.util.Random;
public class Mix {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("请输入字符串");
        String str = sc.next();

        char[] chs = new char[str.length()];

        for(int i = 0 ; i < str.length() ; i++){
           chs[i] = str.charAt(i);
        }

        Random r = new Random();
        char temp = ' ';

        for(int i = 0 ; i < str.length() ; i++){
            
            int index = r.nextInt(str.length());
            temp = chs[i];
            chs[i] = chs[index];
            chs[index] = temp ;

        }

        String result = new String(chs);
        System.out.println(result);

        sc.close();
        
    }
    
}
