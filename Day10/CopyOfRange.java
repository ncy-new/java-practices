package Day10;

public class CopyOfRange {
    public static void main(String []args){
        int[] arr = {1,2,3,4,5};
        int[] newarr = copyOfRange(arr, 2, 4);
        for(int i = 0; i < newarr.length ; i++){
            System.out.print(newarr[i] + " ");
        }

    }
    public static int[] copyOfRange(int[] arr,int from, int to){
        int[] newarr = new int[to - from];
        int b = 0;
        for (int i = from ; i < to ; i++){
            newarr[b] = arr[i] ;
            b++;
        }
        return newarr;
    }
    
}
