package Day31;

import java.util.Scanner;
import java.util.ArrayList;

public class GradeImport {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        
        System.out.println("请输入分数");

        int grade = sc.nextInt();
        int count = 0 ;

        ArrayList<Integer> grades = new ArrayList<>();

        while(grade != -1){

            if(grade >= 60 && grade <= 100){
                count++;
                grades.add(grade);

            }else if(grade < 60 && grade >= 0){
                grades.add(grade);

            }

            grade = sc.nextInt();

        }

        System.out.println("及格的人数" + count);
        System.out.println("平均分" + getAvg(grades));

        sc.close();
    }

    public static double getAvg(ArrayList<Integer> grades ){
        
        int sum = 0;

        for(int g : grades){
            sum += g ;
        }

        return (double)sum / (double)grades.size();
    }
}
