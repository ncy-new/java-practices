package Day7;
import java.util.Random;
public class QiuHe {
    public static void main(String[] args) {

        int[] arr = new int[10];

        Random r = new Random();
        
        for (int i = 0 ; i < arr.length ; i++){
            int num = r.nextInt(100) + 1 ;
            arr[i] = num ; 
        }

        int sum = 0 ;
        for (int i = 0 ; i < arr.length ; i++){
            sum = sum + arr[i];
        }
        System.out.println("数组的和为" + sum);

        int avg = sum / arr.length ;
        System.out.println("数组的平均数" + avg);


        int count = 0;
        for (int i = 0 ; i < arr.length ; i++){
            if (arr[i] < avg){
                count ++ ;
            }
        }
        System.out.println("有" + count + "个数据比平均值少");
    }
}
