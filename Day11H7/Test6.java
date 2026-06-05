package Day11H7;
import java.util.Scanner;
public class Test6 {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);

        System.out.println("请输入密码");
        int num = sc.nextInt();

        int count = getCount(num);
        int[] arr = getArr(count, num);
        int[] newarr = getChange(arr);
        int result = getResult(newarr);

        System.out.println("加密后的密码为 " + result);

        sc.close();
    }
    //求每位数字
    public static int getCount(int num){
        int temp = num;
        int count = 0;

        while(temp != 0 ){
            temp = temp / 10;
            count++;
        }
        return count ;
    }
    public static int[] getArr(int count, int num){
        //从高位得起
        int[] arr = new int[count];
        for(int i = count ; i >= 0 ; i--){
            arr[i] = num % 10 ;
            num = num / 10 ;
        }
        return arr;

    }

    public static int[] getChange(int[] arr){
        for(int i = 0 ;i < arr.length ; i++){
            arr[i] = (arr[i] + 5) % 10;
        }
        return arr;
    }
    //改变每位数

    public static int getResult(int[] newarr){
        int result = 0;
        for(int i = 0 ; i < newarr.length ; i++){
            result = result * 10 + newarr[i] ;
        }
        return result ;
    }
}