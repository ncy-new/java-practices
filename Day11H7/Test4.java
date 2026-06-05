package Day11H7;

public class Test4 {
    public static void main(String []args){
        int[] arr1 = {1, 2, 3, 4, 5};
        int[] arr2 = copyArr(arr1);
        
        for(int i = 0 ; i < arr2.length ; i++){
            System.out.print(arr2[i] + " ");
        }
    }
    public static int[] copyArr(int[] arr1){
        int[] arr2 = new int[arr1.length];
        for(int i = 0 ; i < arr1.length ; i++){
            arr2[i] = arr1[i] ;
        }
        return arr2;
    }
    
}
