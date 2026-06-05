package Day18;
import java.util.ArrayList;
public class ArrList {
    public static void main(String[] args) {
        ArrayList<String> arr = new ArrayList<>();
        arr.add("123");

        int len = arr.get(0).length();

        for(int i = 0 ; i < len ; i++) {
            System.out.println(arr.get(0).charAt(i));
        }
    }   
 
}
