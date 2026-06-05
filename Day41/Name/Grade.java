package Day41.Name;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Grade {
    public static void main(String[] args){
        List<String> list = new ArrayList<>();
        try(
            BufferedReader br = new BufferedReader(new FileReader("Day41\\Name\\write.txt"));
            BufferedWriter bw = new BufferedWriter(new FileWriter("Day41\\Name\\outputGrade.txt"))
        ){

            String line;
            while((line = br.readLine()) != null){
                list.add(line);
            }

            Collections.sort(list,(a,b) -> {
                String[] arr1 = a.split(",");
                String[] arr2 = b.split(",");

                int a1 = Integer.parseInt(arr1[1]);
                int b1 = Integer.parseInt(arr2[1]);

                return b1 - a1;
            });

            for(String s : list){
                bw.write(s);
                bw.newLine();
            }
        }catch(IOException e){
            e.printStackTrace();
        }
    }
}
