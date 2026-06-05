package Day38;

public class Arr1 {
    public static void main(String[] args){

        int[] arr = {2,4,6,8,10};
        int sum = 0 ;
        for(int i : arr){
            sum += i ;
        }

        double avg = (double) sum / arr.length;
        System.out.println("平均数为" + avg);

    }
}
