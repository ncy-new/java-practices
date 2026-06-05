package Day18.Students;
import java.util.ArrayList ;
public class StudentsTest {
    public static void main(String[] args) {
        ArrayList<Student> student = new ArrayList<>();

        Student s1 = new Student("宁宁", 18);
        Student s2 = new Student("流星雨", 18);

        student.add(s1);
        student.add(s2);


        for(int i = 0 ; i < student.size() ; i++){
            Student stu = student.get(i) ;
            System.out.println(stu.getName() + stu.getAge());
        }

    }
}
