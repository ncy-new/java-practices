package Day10;

public class DifferentFill {
    public static void main(String []args){
        int[] arr = {1,2,3,4,5};
        fill(arr, 2, 4, 0);

        for (int i = 0; i < arr.length ; i++){
            System.out.print(arr[i] + " ");
        }

    }
    public static int[] fill(int[] arr,int fromIndex,int toIndex,int value){
        int length = toIndex - fromIndex ;
        int[] arrnew = new int[length];

        for(int i = fromIndex ; i < toIndex ; i++){
            
            int j = 0;
            arr[i] = arrnew[j];
            j++;
        }
        return arrnew;

    }
}
