package Day18;
import java.util.Scanner;
public class NumberChage {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一串数字 长度小于等于9");
        String num = sc.next();

        boolean judge = getJudge2(num) && getJudge1(num) ;

        //创建罗马数字数组
        String[] numArrStrings = {"", "I", "II", "III", "IV", "V", "VI", "VII", "VIII", "IX"};

        //转换成罗马数字

        if(judge){
            getString(num, numArrStrings);
            System.out.println(getString(num, numArrStrings));
        }

        sc.close();

    }

    //1. 长度小于等于9

    //2. 只能是罗马数字

    //3. 罗马数字： I II III IV V VI VII VIII IX ""
    
    //前面两个判断可以用boolean来


    public static boolean getJudge1(String num){
        char[] numArr = new char[num.length()];

        for(int i = 0 ; i < num.length(); i++){
            numArr[i] = num.charAt(i);
            if(!Character.isDigit(numArr[i])){
                System.out.println("非全数字字符串，请重新输入");
                return false ;
            }
        }
        return true ;   
    }



    public static boolean getJudge2(String num){
        boolean result = num.length() <= 9 ;
        if(!result){
            System.out.println("字符串长度大于9 请重新输入");
        }
        return result;
     
    }

    public static String getString(String num , String[] numArrStrings){

         char[] numChar = new char[num.length()];



        String[] numArr = new String[num.length()];

        //2. 把数组中每一个数字替换成罗马数字的

        for(int i = 0 ; i < num.length(); i++){

            numChar[i] = num.charAt(i);
        }

        for(int i = 0 ; i < num.length(); i++){

            numArr[i] = numArrStrings[numChar[i] - '0'];

        }
        //直接把数字加到StringBuilder
        StringBuilder newString = new StringBuilder();

        //
        for(int i = 0 ; i < num.length(); i++){
            newString.append(numArr[i]).append(" ");
        }
        String result = newString.toString();
        // String result = numArr.toString();
        //对数组调用toString的方法会得到地址值，不行。得用StringBuilder



        return result;
    }


}


