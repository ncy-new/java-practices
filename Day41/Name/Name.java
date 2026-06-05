package Day41.Name;
import java.io.*;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public class Name {
    public static void main(String[] args){
        List<String> list = new ArrayList<>();
        try(
            BufferedReader br = new BufferedReader(new FileReader("Day41\\Name\\write.txt"));
            BufferedWriter bw = new BufferedWriter(new FileWriter("output.txt"))
        ){
            String line;

            while((line = br.readLine()) != null){
                list.add(line);
            }
            Collections.sort(list, (a,b) -> {
                String name1 = a.split(",")[0];
                String name2 = b.split(",")[0];
                return name1.compareTo(name2);
            });
            for(String e : list){
                bw.write(e);
                bw.newLine();
            }
        }catch(IOException e){
            e.printStackTrace();
        }
    }
}
