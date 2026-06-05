package Day6;

public class Again {
    public static void main(String []args){
        int count = 0 ;
        int height = 8844430 ;
        double paper = 0.1 ;
        while (paper < height){
            paper = paper*2;
            count ++ ;
        }
        System.out.println(count);
    }
    
}
