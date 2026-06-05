package Day7;

public class VaryChongzhi {
    public static void main(String []args){
        int[] arr = {1,2,3,4,5,6,7,8,9,10};

        for (int i = 0 ; i < arr.length ; i++){
            if (arr[i] % 2 == 1){
                arr[i] = arr[i]* 2;
            } else {
                arr[i] = arr[i]/2;
            }
        //这里的数组已经改变，重新赋值了
        }
        //一个循环最好只做一件事情
        //这样思路清晰
        //上个循环已经做了判断和重新赋值，那么打印最好再开一个
        for (int i = 0; i < arr.length ; i++){
            System.out.println(arr[i]);
        }
    }
}
