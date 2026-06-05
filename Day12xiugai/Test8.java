package Day12xiugai;
import java.util.Random;
public class Test8 {
    public static void main(String[] args){
        int[] arr = {2, 588 , 888, 1000, 10000};

        for(int i = 0 ; i < arr.length ; i++){
            Random r = new Random();
            int randomIndex = r.nextInt(5);
            int temp = arr[i];
            arr[i] = arr[randomIndex];
            arr[randomIndex] = temp ;
        }

        for(int j = 0 ; j < arr.length ; j++){
            System.out.println(arr[j]);
        }
    }
}


    