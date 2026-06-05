package Day8;

public class Compare {
    public static void main(String []args){
        int[] arr = {1,5,7,3,8,10};

        System.out.println(getMax(arr));
    
    }

    public static int getMax(int[] arr){
        int max = arr[0];
        for (int i = 0 ; i < arr.length ; i++){
            if (max < arr[i]){
                max = arr[i];
            }
        }
        return max;
    }
}
