package Day41.Name;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Choose {
    public static void main(String[] args){
        try(
        BufferedReader br = new BufferedReader(new FileReader("Day41\\Name\\write.txt"));
        BufferedWriter bw = new BufferedWriter(new FileWriter("Day41\\Name\\outputChoose.txt"))
        ){
            String line;
            while((line = br.readLine())!= null){
                String[] arr = line.split(",");
                if(Integer.parseInt(arr[1]) >=90){
                    bw.write(line);
                    bw.newLine();
                }
            }
            
        }catch(IOException e){
            e.printStackTrace();
        }
        


    }
}
