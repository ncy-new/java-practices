package Day9;
import java.util.Scanner;


/*
1 在主方法中通过键盘录入三个整数。
2 定义一个方法，方法接收三个整数变量，
3 在方法中从大到小依次打印三个变量。

结果需要是：
请输入第一个整数：10
请输入第二个整数：30
请输入第三个整数：20
从大到小的顺序是： 30 20 10 */

public class GetLineUp {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);

        int[] arr = new int[3];
        int[] arr2 = new int[3];
        int[] arr3 = new int[3];

        System.out.println("请输入第一个整数");
        arr[0] = sc.nextInt();

        System.out.println("请输入第二个整数");
        arr[1] = sc.nextInt();

        System.out.println("请输入第三个整数");
        arr[2] = sc.nextInt();

        arr3 = lineUp(arr, 0, 0, 0, arr2);
        //创建原数组接收num123
        for (int a = 0 ; a < arr3.length ; a++){
            System.out.print(arr3[a] + " ");
        }
        sc.close();
        

    }

    public static int[] lineUp(int[] arr,int num1,int num2,int num3,int[] arr2){
        //从大到小依次赋值给数组
        for (int i = 0 ; i < arr.length ; i++){
            int k = 2;
            int count = 0;
            for (int j = 1 ; j < arr.length ; j++){
                if (arr[i] < arr[j]){
                    count ++;
                    continue;
                } else {
                    break;
                }
            }
            arr2[i] = arr[k - count];
        }
        return arr2;
        //打印
    }

    
}
