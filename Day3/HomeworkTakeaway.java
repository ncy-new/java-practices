package Day3;

public class HomeworkTakeaway {
    public static void main(String []args){
        double meat = 24 ;
        double bean = 8 ;
        double rice = 3 ;
        double way1 = (meat + bean + rice) * 0.8 ;
        double way2 = (meat + bean + rice) - 16 ;
        double mini = way1 < way2 ? way1 : way2 ;
        System.out.println (mini);
    }
    
}
