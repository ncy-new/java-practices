package Day8;
import java.util.Random;
public class Many {
    public static void main(String []args){
        Random r = new Random();
        int[] arr1 = new int[5];
        int[] arr2 = new int[5];
        String sum = " ";

        for (int i = 0 ; i < arr1.length ; i++){
            int num = r.nextInt(100);
            arr1[i] = num ;
            sum = sum + " " + arr1[i];
        }
        System.out.println(sum);

        //排序
        int left = -1;
        int right = arr1.length ;
        for (int i = 0 ; i < arr1.length ; i++){
            if (arr1[i] % 2 == 1){
                left++;
                arr2[left] = arr1[i];
            }else if(arr1[i] % 2 == 0){
                right--;
                arr2[right] = arr1[i];
            }
        }

        String allNum = "";
        for (int l = 0 ; l < arr2.length ; l ++){
            allNum += " " + arr2[l];
        }
        System.out.print(allNum);

    }
}
