package Day41.Name;

import java.io.*;
import java.io.BufferedReader;
import java.io.FileReader;

public class Count{
    public static void main(String[] args){
        int count = 0;
        try(
        BufferedReader br = new BufferedReader(new FileReader("Day41\\Name\\write.txt"))
        ){
            while(br.readLine() != null){
                count++;
            }
            System.out.println("打印了" + count + "行");
        }catch(IOException e){
            e.printStackTrace();
        }

    }  
}