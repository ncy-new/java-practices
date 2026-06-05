package Day32.ErrorIO;

import java.util.Map;
import java.util.HashMap;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;

public class Test {
    public static void main(String[] args) {

        Map<String, Integer> map = new HashMap<>();

        File file = new File("students.txt");

        if(!file.exists()){
            System.out.println("文件不存在,请检查路径" + file.getAbsolutePath());
            return;
        }

        try(BufferedReader br = new BufferedReader(new FileReader(file))){
            String line;
            while ((line = br.readLine()) != null) {
            String[] parts = line.split(",");
            if(parts.length != 3){
                throw new FormatException("格式错误,跳过该行");
            }

            try{
                int score = Integer.parseInt(parts[2]); 

                if (map.containsKey(parts[0])) {   
                    throw new DuplicateStudentException("学生姓名重复,跳过该行");
                }

                map.put(parts[0], score);
            

            }catch(NumberFormatException e){
                System.out.println("成绩格式错误");
                continue; 
            }
        }

        }catch(IOException e){
             e.printStackTrace(); 
        }catch(FormatException e){
             System.out.println(e.getMessage()); 
        }catch(DuplicateStudentException e){
            e.printStackTrace(); 
        }
            

        int numOfStudents = map.size();

        int totalScore = 0;
        for(Map.Entry<String, Integer> entry : map.entrySet()){
            totalScore += entry.getValue();
        }

        double avg = (double) totalScore / numOfStudents;

        int maxScore = 0;
        for(Map.Entry<String, Integer> entry : map.entrySet()){
            if(entry.getValue() > maxScore){
                maxScore = entry.getValue();
            }
        }

        File file2 = new File("result.txt");
        
        try(BufferedWriter bw = new BufferedWriter(new FileWriter(file2))){

            bw.write("有效人数：" + numOfStudents);
            bw.newLine();
            bw.write("平均分：" + avg);
            bw.newLine();
            bw.write("最高分："+ maxScore);

        }catch(IOException e){
            e.printStackTrace();
        }
        
    }
    
    
}
