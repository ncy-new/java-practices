package Day20;
import java.util.Scanner;
public class CollectChar {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入字符串");
        String s1 = sc.next();

        int zimu = 0 ;
        int num = 0 ;
        char[] chs = new char[s1.length()];

        for(int i = 0 ; i < s1.length() ; i++){
            chs[i] = s1.charAt(i);

            if ( (chs[i] >='a')&&(chs[i] <= 'z') || (chs[i] >= 'A') && (chs[i] <= 'Z')){
                zimu ++ ;
            } else if (chs[i] >='0' && (int)chs[i] <='9'){
                num ++ ;
            }
        }

        System.out.println("字母的个数为" + zimu + " 数字的个数为" + num);
        sc.close();
    }
    
}
