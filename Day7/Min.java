package Day7;

public class Min {
    public static void main(String []args){
        int[] arr = {33,5,22,44,55};
        int min = arr[0];

        //i 可以等于1，因为i=0时是和自己比较
        
        for (int i = 1 ; i < arr.length ; i++){
            if (min > arr[i]){
                min = arr[i];
            }
        }
        System.out.println(min);
    }
    
}
