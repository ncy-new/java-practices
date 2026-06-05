package Day11H7;
import java.util.Scanner;
public class Test5 {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        System.out.println("依次输入6个评委的分数");
        int num1 = sc.nextInt() ;
        int num2 = sc.nextInt() ;
        int num3 = sc.nextInt() ;
        int num4 = sc.nextInt() ;
        int num5 = sc.nextInt() ;
        int num6 = sc.nextInt() ;
        //打分可以用循环的形式！
        //遗漏了判断数字的取值范围 用if判断
        //如果超出范围，还要添加重新输入的提醒噢

        int[] arr = {num1,num2,num3,num4,num5,num6};

        int max = getMax(num1, num2, num3, num4, num5, num6);
        int min = getMin(num1, num2, num3, num4, num5, num6);
        double count = grade(arr, max, min);

        System.out.println("最后的分数为 " + count);

        sc.close();

    }
    public static int getMax(int num1,int num2,int num3,int num4,int num5,int num6){
        int[] arr = {num1,num2,num3,num4,num5,num6};
        //创建数组
        //选出最大和最小值 然后再把他们剪掉就可以
        int max = arr[0];
        for (int a = 0 ; a < 6 ; a++){
            if(max < arr[a]){
                max = arr[a];
            }
        }
        return max ;

    }
    public static int getMin(int num1,int num2,int num3,int num4,int num5,int num6){
        int[] arr = {num1,num2,num3,num4,num5,num6};
        //创建数组
        //选出最大和最小值 然后再把他们剪掉就可以
        int min = arr[0];
        for (int a = 0 ; a < 6 ; a++){
            if(min > arr[a]){
                min = arr[a];
            }
        }
        return min ;

    }



    public static double grade(int[] arr , int max, int min){
        int sum = 0;
        for(int i = 0 ; i < arr.length ; i++){
            sum = sum + arr[i];
        }
        int newsum = sum - min - max ;
        double count = newsum / 4;
        return count;
    }
}