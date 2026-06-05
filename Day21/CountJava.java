package Day21;

public class CountJava {
    public static void main(String[] args) {

        String str = "Java语言是面向对象的,Java语言是健壮的,Java语言是安全的,Java是高性能的,Java语言是跨平台的";
        String target = "Java" ;

        int count = 0 ;


        while(str.indexOf(target) != -1){

            int index = str.indexOf(target);
            //找到Java第一次在的位置
            String sub = str.substring(index + 4);
            //截取Java之后的部分

            str = sub ;

            count ++ ;

        }

        System.out.println(count);
    }

    
}
