package Day19;

public class ArrayUtil {

    private ArrayUtil(){}

    public static String printArr(int[] arr){
        StringBuilder link = new StringBuilder();
        for(int i = 0 ; i < arr.length ; i++){
            link.append(arr[i]).append(", ");
        }

        String result = link.toString();
        String finalResult = "[ " + result + " ]" ;
        return finalResult;
    }

    public static double getAverage(int[] arr){

        int sum = 0 ;
        for(int i = 0 ; i < arr.length ; i++){
            sum += arr[i];
        }
        double result = (double)(sum / arr.length);

        return result ;
        
    }
    
}
