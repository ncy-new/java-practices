package Day6;

public class year {
    public static void main(String []args){
        int pri = 1949 ;
        int now = 2019 ;
        int temp = now ;
        
        while (temp >= pri){
            temp = temp - 12;
            System.out.println(temp);
        }
    }
}
