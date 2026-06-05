package Day39;

public class Choose{
    public static void main(String[] args){
        int[] arr = {5, 3, 8, 2};

        for(int i = 0 ; i < arr.length - 1; i++){
            int minIndex = i;

            for(int j = i+1 ; j < arr.length ; j++){
                if(arr[j] < arr[i]){
                    minIndex = j;
                }
            }
            int temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;
        }

        for(int i : arr){
            System.out.print(i);
        }
    }
}
