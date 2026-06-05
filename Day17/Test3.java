package Day17;
import java.util.Scanner;
import java.util.Arrays;
public class Test3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入字符串");
        String line = sc.nextLine();

        char[] lineArr = getArr(line);
        
        char[] newArr = getNewArr(lineArr);

        getString(newArr);

        sc.close();
        
    }
    //1. 获取字符串:需要调用方法:charAt()，转换成数组（原字符串， 新创建的数组）

    //2. 调换数组位置（数组， 新数组）

    //3.重新连接成字符串并输出（新数组， 字符串）,或者直接遍历数组

    public static char[] getArr(String line){

        char[] lineArr = new char[line.length()];

        for(int i = 0 ; i < line.length(); i++){
            lineArr[i] = line.charAt(i);
        }

        return lineArr ;
    }

    public static char[] getNewArr(char[] lineArr){

        for(int i = 0 , j = (lineArr.length-1) ; i < j ; i++, j--){
            char temp = lineArr[i];
            lineArr[i] = lineArr[j];
            lineArr[j] = temp ;
        }

        return lineArr ;
    }

    public static void getString(char[] lineArr){

        String result = Arrays.toString(lineArr);
        //需要导包，调用专门的把数组变成字符串的方法
        //不能直接调用toString()
        System.out.println(result);

    }
}
