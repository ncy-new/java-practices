package Day26.IOLearn;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class Learn {
    public static void main(String[] args){
        
        Student s = new Student("李四", 22);

        //把上面的字节流包装成对象流，这样就可以直接通过这个流写出一个对象
        try(ObjectOutputStream oos = new ObjectOutputStream (new FileOutputStream("student.dat"))){
            oos.writeObject(s);
            //执行序列化
            System.out.println("对象已保存");

        }catch(IOException e){
            e.printStackTrace();
        }
       
        //创建一个能把字节写入文件的基础流

        //写出对象
        
    }
    
}
