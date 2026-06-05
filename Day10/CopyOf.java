package Day10;

public class CopyOf {
    public static void main(String []args){
        int[] arr = {1,2,3,4,5};
        int[] newarr = copyOf(arr, 3);
        for (int i = 0 ; i < newarr.length ; i++){
            System.out.print(newarr[i] + " ");
        }

    }
    public static int[] copyOf(int[] arr, int newLength){
        int[] newarr = new int[newLength];
        int b = 0;
        for(int a = 0 ; a < newLength ; a++){
            
            newarr[b] = arr[a] ;
            //注意赋值的顺序！！！！！！
            b++;

        }
        return newarr;

    }
}
