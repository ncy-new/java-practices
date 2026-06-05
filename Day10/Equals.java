package Day10;

public class Equals {
    public static void main(String []args){
        int[] arr1 = {1,2,3};
        int[] arr2 = {1,2,3};
        int count = equals(arr1, arr2);
        if(count == arr1.length){
            System.out.println("数组完全相等");
        }else{
            System.out.println("数组不相等");
        }

    }
    public static int equals(int[] arr1,int[] arr2){
        int count = 0;
        if (arr1.length == arr2.length){

            for (int i = 0 ; i < arr1.length ; i++){
                if (arr1[i] == arr2[i]){
                    count ++;
                    continue;
                } else {
                    break;
                }
            }
            
        }else{
            count = 0;
        }
        return count ;

    }
}
