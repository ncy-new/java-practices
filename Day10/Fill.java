package Day10;

public class Fill {
    public static void main(String []args){
        int[] arr = {1,2,3,4,5};
        arr = fill(arr, 0);

        for (int a = 0 ; a < arr.length ; a++){
            System.out.print(arr[a] + " ");
        }

    }
    public static int[] fill(int[] arr,int value){
        for (int i = 0; i < arr.length ; i++){
            value = 0 ;
            arr[i] = value ;
        }
        return arr ;

    }
}
