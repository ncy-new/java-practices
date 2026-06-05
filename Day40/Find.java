package Day40;
public class Find{
    //数组：[1,2,2,2,3]
    //找第一个 2 的位置
    public static void main(String[] args){
        int[] arr = {1, 2, 2, 2, 3};
        System.out.println(get(arr, 2));
    }

    public static int get(int[] arr, int num){
        //逻辑是一半一半地找
        int left = 0;
        int right = arr.length - 1;
        int mid = left + (left + right)/2;
        int result = mid;
        while(left <= right){
            if(arr[mid] == num){
                result = mid;
                break;
            }else if(num < arr[mid]){
                mid = right - 1;
            }else{
                mid = left + 1;
            }
        }
        while(arr[result] == arr[mid]){
            --result;
        }
        return result;
    }
}