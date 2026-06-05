package Day6;
public class Hymalayas {
    public static void main(String []args){
     //定义一个变量记录山峰高度
     double height = 8844430 ;
     //定义一个变量记录纸张的初始厚度
     double paper = 0.1 ;
            
     //定义一个变量统计次数
     int count = 0 ;
     //循环折叠纸张

         while(paper < height){
            paper = paper * 2 ;
            count ++ ;
         }
         System.out.println(count);
         
    }
        
}
    

