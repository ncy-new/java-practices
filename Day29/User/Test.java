package Day29.User;

import java.util.Scanner;
import java.io.*;

public class Test {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        try(BufferedWriter bw = new BufferedWriter(new FileWriter("text.txt"))){

            System.out.println("请输入内容（输入exit退出）");

            String line;
        
         while((line = sc.nextLine()) != null){

                if(!(line.equals("exit"))){
                    break;
                }

                bw.write(line);
                bw.newLine();
                bw.flush();

                System.out.println("已记录" + line);
                sc.close();

            }

        } catch (IOException e) {
            System.out.println("文件处理异常，已中断");
        }
        
    }
    
}
