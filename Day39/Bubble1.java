package Day39;

public class Bubble1 {
    public static void main(String[] args){
        int[] arr = {5, 3, 8, 2};

        for(int i = 0 ; i < arr.length ; i++){
            boolean swapped = false;

            for(int j = 0 ; j < arr.length - 1 ; j++){

                if(arr[j] > arr[j + 1]){
                    int temp = arr[j + 1];
                    arr[j + 1] = arr[j];
                    arr[j] = temp;
                    swapped = true;
                }
            }

            if(!swapped){
                break;
            }
        }

        for(int i : arr){
            System.out.print(i);
        }
    }
}
