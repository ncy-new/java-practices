package Day20;
import java.util.Scanner;
public class Same {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入字符串");
        String str = sc.nextLine();
        char[] chs = new char[str.length()];

        StringBuilder getStr = new StringBuilder();

        for(int i = 0 ; i < str.length() ; i++){

            chs[i] = str.charAt(i);
            getStr.append(chs[i]);

        }

        if(getJudge(getStr, str)){
            System.out.println("是对称的字符串");
        }else{
            System.out.println("不是对称的字符串");
        }

        sc.close();



        //reverse()方法表示反转
    }
    public static boolean getJudge(StringBuilder getStr, String str){
            StringBuilder newS = getStr.reverse();
            String newStr = newS.toString();

            if(newStr.equals(str)){
                return true;
            }else{
                return false;
            }
        }
    
}
