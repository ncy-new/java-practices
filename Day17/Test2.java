package Day17;

import java.util.StringJoiner;

public class Test2 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3};
        String newString = getString(arr);
        System.out.println(newString);

    }


    
    public static String getString(int[] arr){
        StringJoiner stringArr = new StringJoiner(", ", "[", "]");
        for(int i = 0 ; i < arr.length ; i++){
            stringArr.add(String.valueOf(arr[i]));
        }
        String newString = stringArr.toString();
        
        return newString;
    }

}



