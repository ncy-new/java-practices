package Day6;

public class yearRun {
    public static void main(String []args){
        int year = 1988 ;
        while (year < 2019){
            year ++ ;
            if (year % 400 == 0||year % 4 == 0 && year % 100 != 0){
                System.out.println(year);
            } 
            
        }
    }
}
