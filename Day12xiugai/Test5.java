package Day12xiugai;
import java.util.Scanner;
public class Test5 {
    public static void main(String []args){
        int[] arr = getNum();
        int max = getMax(arr);
        int min = getMin(arr);
        int temp = getSum(max , min , arr);
        double avg = getAvg(temp , arr);

        System.out.println("平均分为" + avg );

    }
    public static int[] getNum(){
        Scanner sc = new Scanner(System.in);
        System.out.println("请六位评委打分");
        int[] arr = new int[6];

        for(int i = 0 ; i < arr.length ; i++){
            int score = sc.nextInt();
            //先输入赋值，之后才能判断
            //先给score，判断是否达到赋值要求，之后再赋值给数组
            if (score <= 100 && score >=0 ){
                arr[i] = score ;
            }else{
                System.out.println("错误的分数！");
                i--;
            }
        }
        sc.close();
        return arr;
    }
    //评委输入得分
    //判断分数范围
    //计算次数，达到六就可以
    public static int getMax(int[] arr){
        int max = arr[0];
        for (int i = 1 ; i < arr.length ; i++){
            if(arr[i] > max){
                max = arr[i];
            }
        }
        return max;
    }

    public static int getMin(int[] arr){
        int min = arr[0];
        for (int i = 1 ; i < arr.length ; i++){
            if(arr[i] < min){
                min = arr[i];
            }
        }
        return min;
    }
    //找到最大值和最小值，然后删去

    public static int getSum(int max , int min ,int[] arr){
        int sum = 0 ;
        for(int i = 0 ; i < arr.length ; i++){
            sum = sum + arr[i];
        }
        int temp = sum - max - min ;
        return temp ;

    }
    //求和算出平局分

    public static double getAvg(int temp, int[] arr){
        double avg = (double) (temp / (arr.length - 2));
        return avg;
    }
}
