package Day18;
import java.util.Scanner ;
public class TaxChange {
    public static void main(String[] args) {
        //把特定数字转换成特定字符的方法：把特定字符存储在数组里
        //推理步骤可以用逆推
        //存储一个char数组

        char[] hanZiArr = {'零', '壹', '贰', '叁', '肆', '伍', '陆', '柒', '捌', '玖' } ;
        String[] danweiArr = {"百万", "十万", "万", "千", "百", "十", "个"};

        //1. 获取每一位上的数字
        Scanner sc  = new Scanner(System.in);
        System.out.println("请输入金额");
        String num = sc.next();
        char[] number = new char[7];
        //char字符表示的是asc码表的数字

        int offset = number.length - num.length() ;

        //防止数组向右补齐 需要改变

        for(int i = 0 ; i < 7; i++ ){
            if(i < offset){
                number[i] = '0' ;
                //注意数据类型的统一
            }else{
                number[i] = num.charAt(i - offset);
                //现在i都是代表为0的位 而charAt的右边默认值为0，因此需要减去前面为0的位数
                 
            }
             
        }
        
        //2. 把它们转换成中文,要存到一个新的数组
        //3. 加上单位 (StringBuilder)还要创建一个单位的数组
        System.out.println(getArr(number, hanZiArr, danweiArr));

        sc.close();
    }

    //创建一个有序的中文数组

    public static String getArr(char[] number, char[] hanZiArr, String[] danweiArr){
        char[] result  = new char[7];
        StringBuilder newResult = new StringBuilder();

        for(int i = 0 ; i < number.length; i++ ){
            result[i] = hanZiArr[number[i] - '0'] ;
            //注意数据类型 char的话要从asc码表把char转换成数字，所以要-'0'

            //result是从高到低存储的，单位也是从高到低存储的。要分清
            
            newResult.append(result[i]).append(danweiArr[i]);

        }

        String finalResult = newResult.toString();

        return finalResult ;

    }
}
