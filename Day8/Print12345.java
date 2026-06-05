package Day8;

public class Print12345 {
    public static void main(String []args){
        int[] arr = {1,2,3,4,5};

        String Deshu = "" ;

        for(int i = 0 ; i < arr.length ; i++){
            Deshu = Deshu + " " + arr[i];
        
        }
        System.out.println(Deshu);
    }
}
