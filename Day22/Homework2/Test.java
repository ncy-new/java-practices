package Day22.Homework2;

import java.util.ArrayList;

public class Test {
    public static void main(String[] args) {
        
        ArrayList<Teacher> teacherList = new ArrayList<>();

        teacherList.add(new Teacher("赵老师","javase"));
        teacherList.add(new Teacher("钱老师","javaee"));
        teacherList.add(new Teacher("孙老师","php"));
        teacherList.add(new Teacher("李老师","python"));

        for(Teacher teacher : teacherList){
            System.out.println("姓名：" + teacher.getName() + "专业：" + teacher.getMajor());
        }

    }
    
}
