package Day8;
import java.util.Scanner;
public class Lineup {
    public static void main(String []args){
        int[] arr1 = {12,14,23,45,66,68,70,77,90,91};

        System.out.println("请输入一个整数");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        int[] arr2 = new int[11];

        //定义变量表示要插入的位置
        int index = 0 ;

        for (int i = 0 ; i < arr1.length ; i++){
            if (num >= arr1[i]){
                arr2[i] = arr1[i];

                //记录下插入的位置
                index = i+1;
                //它会随着i的变化而变化,刚好占据位置

            }else if (num < arr1[i]){
                arr2[i+1] = arr1[i] ;
            }
        }
        
        arr2[index] = num ;
        String allNum = "";

        for (int i = 0 ; i < arr2.length ; i++){
            allNum = allNum + " " + arr2[i];
        }
        System.out.println(allNum);
        sc.close();
    }
}
