package LibraryClass.T12;

import java.io.*;
import java.util.*;

public class Random {
    public static void main(String[] args) {

        try{

            //存储

            BufferedWriter bw = new BufferedWriter(new FileWriter("source.dat"));


            for(int i = 0 ; i < 200 ; i++){

                Random rand = new Random();
                int num = rand.nextInt(101) + 100 ;

                bw.write(num + "\n");
            }

            bw.close();


            //读取、存储次数

            BufferedReader br = new BufferedReader(new FileReader("source.dat"));

            List<Integer> numbers = new ArrayList<>();
            List<Integer> counts = new ArrayList<>();
            String line;

            while((line = br.readLine()) != null){

                int num = Integer.parseInt(line);
                int index = numbers.indexOf(num);

                if(index == -1){

                    numbers.add(num);
                    counts.add(1);

                }else{
                    counts.set(index, counts.get(index) + 1);

                }
            }

                br.close();


                //打印
                System.out.println("重复数字及出现次数");

                for(int i = 0 ; i < numbers.size(); i++){

                    if(counts.get(i) > 2){
                        System.out.println("数字：" + numbers.get(i) + " 次数" + counts.get(i));
                    }

                }

                br = new BufferedReader(new FileReader("source.dat"));
                List<Integer> newNumbers = new ArrayList<>();

                while((line = br.readLine()) != null){
                    newNumbers.add(Integer.parseInt(line));
                }

                br.close();

                newNumbers.add(99, 120);

                newNumbers.set(newNumbers.size() - 1, 199);

                bw = new BufferedWriter(new FileWriter("source.dat"));

                for(Integer n : newNumbers){
                    bw.write(n + "\n");
                }
                bw.close();

                System.out.println("修改完成");



        }catch(IOException e){

            e.printStackTrace();
        }

    }

}