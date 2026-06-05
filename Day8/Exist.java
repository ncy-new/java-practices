package Day8;

public class Exist {
    public static void main(String[] args){
        int[] arr = {1, 5, 8, 12, 56, 89, 34, 67};
        
        contains(arr,89);
        System.out.println(contains(arr,89));


    }
    public static boolean contains(int[] arr,int number){
        for (int i = 0 ; i < arr.length ; i++){
            if(number == arr[i]){
                return true;
            }

        }
        return false;
    }
}
