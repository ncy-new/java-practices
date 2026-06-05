package Day14.String;
import java.util.Scanner;
public class BieChongFu {
    public static void main(String[] args) {
        //1. 键盘录入一个字符串
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个字符串");
        String str = sc.next();

        //2.统计字符串大小写、数字字符出现的次数
        int bigCount = 0 ;
        int smallCount = 0 ;
        int numberCount = 0 ;

        for(int i = 0 ; i < str.length() ; i ++){
            char c = str.charAt(i);
            if(c >= 'a' && c <= 'z' ){
                smallCount++;
            }else if(c >='A' && c <= 'Z'){
                bigCount++;
            }else{
                numberCount++;
            }
        }

        sc.close();

        System.out.println("小写字母的数量为" + smallCount);
        System.out.println("大写字母的数量为" + bigCount);
        System.out.println("数字的数量为" + numberCount);
        //遍历数组
    }
    
}
