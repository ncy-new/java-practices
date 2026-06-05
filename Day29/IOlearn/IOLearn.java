package Day29.IOlearn;

import java.io.File;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;

public class IOLearn {
    public static void main(String[] args){

        BufferedReader br = null ;

        try {

            File file = new File("text.txt");

            FileReader fr = new FileReader(file);
            br = new BufferedReader(fr);

            String line ;
            //循环读取每一行
            while((line = br.readLine()) != null){
                System.out.println(line);
            }
            
        }catch(Exception e){

            System.out.println("异常信息：" + e.getMessage());

        }finally{

            if(br != null){
                try{
                    br.close();
                }catch(IOException e){
                    e.printStackTrace();
                }
            }

        }
    }
}
