package Day21;

public class GetChange {
    public static void main(String[] args) {
        int[] arr = {1,2,3};

        String result = getString(arr);

        System.out.println(result);

    }

    public static String getString(int[] arr){
        StringBuilder arrS = new StringBuilder();

        if (arr == null) {
            return null;
        }

        if (arr.length == 0) {
            return "[]";
        }

        if(arr.length != 0){
            arrS.append("[");

        for(int i = 0 ; i < arr.length-1 ; i++){
            arrS.append(arr[i]);
            arrS.append(", ");
        }

        arrS.append(arr[arr.length-1]);
        arrS.append("]");

        }

        String result = arrS.toString();

        return result ;

    }
    
}
