package Day8;
import java.util.Random;
public class Exchange {
    public static void main(String []args){
        int[] arr = {1,2,3,4,5};
        
        
        /*int temp = arr[0];
        arr[0] = arr[4];
        arr[4] = temp;*/
        

        //交换首位
        /*for (int i = 0 ; i < arr.length ; i++){
            System.out.println(arr[i]);*/



        //全部倒置
        /*
        for (int a = 0 , b = arr.length - 1; a < b ; a++,b--){
            int temp = arr[a];
            arr[a] = arr[b];
            arr[b] = temp;
        }
        
        for (int i = 0 ; i < arr.length ; i++){
            System.out.println(arr[i]);
            
        }*/

        //随机打乱
        Random r = new Random();
        
        for (int i = 0; i < arr.length ; i++){
            int random = r.nextInt(arr.length - 1);
            int temp = arr[i];
            arr[i] = arr[random];
            arr[random] = temp;
        }

        for (int i = 0 ; i < arr.length ; i++){
            System.out.println(arr[i]);
        }
    }
}
