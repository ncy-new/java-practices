package Day8;
import java.util.Random;
public class RandomCount {
    public static void main(String []args){
        Random r = new Random();
        int[] arr = new int[6] ;
        String allnum = "";

        for (int i = 0 ; i < arr.length ; i++){
            int num = r.nextInt(100);
            arr[i] = num ;
            allnum = allnum + " " + arr[i];
        }
        System.out.println("六个随机数为" + allnum);

        int sum = 0;
        for (int i = 0 ; i < arr.length ; i++){
            sum = sum + arr[i];
        }
        System.out.println("和为" + sum);
    }
    
}
