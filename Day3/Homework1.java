package Day3;

public class Homework1 {
    public static void main(String []args){
    double father = 177 ;
    double mother = 165 ;
    double son = (father + mother)*1.08/2;
    double daughter = (father*0.923 + mother)/2 ;
    String height1 = "儿子身高是";
    String height2 = "女儿身高是";
    System.out.println(height1 + son);
    System.out.println(height2 + daughter);
    }
}
