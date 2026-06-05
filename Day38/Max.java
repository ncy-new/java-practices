package Day38;
 
public class Max{
    public static void main(String[] args){
        int[] arr = {3, 7, 2, 9, 1};

        int max = arr[0];
        for(int i = 0 ; i < arr.length ; i++){
            if(max < arr[i]){
                max = arr[i];
            }
        }
    }

    //我记得有更简单的写法，三元运算符？
}