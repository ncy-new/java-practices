package Day16.Homework3;

public class CatTest {
    public static void main(String[] args) {
        Cat[] arr = new Cat[4];

        Cat c1 = new Cat("小咪", 2 , "公", "睡觉");
        Cat c2 = new Cat("汪汪",3 , "母", "抓毛球");
        Cat c3 = new Cat("如来", 5, "母", "傲视");
        Cat c4 = new Cat("嗅嗅",2 , "公", "偷吃");

        arr[0] = c1 ;
        arr[1] = c2 ;
        arr[2] = c3 ;
        arr[3] = c4 ;

        int sum = getSum(arr) ;

        double avg = (double)(sum / arr.length) ;

        System.out.println("平均数为" + avg);
    }

    public static int getSum(Cat[] arr){

        //如果不加static，需要创建对象调用，默认有this
        //用了static可以直接通过类名访问
        
        int sum = 0 ;

        for(int i = 0 ; i < arr.length ; i++){
            sum += arr[i].getAge();
        }

        return sum;
    }
}
