package Day25.practiceLib;

import java.util.Arrays;

public class Test {
    public static void main(String[] args) {
        Employee e1 = new Employee("张三",3,20);
        Employee e2 = new Employee("张四",2,23);
        Employee e3 = new Employee("张五",1,21);
    
        Employee[] employeeArr = {e1 ,e2, e3};

        System.out.println("排序前");

        for(Employee employee : employeeArr){
            System.out.println(employee.getName() + " id为 " + employee.getId() +  " 年龄为 " + employee.getAge());
        }

        Arrays.sort(employeeArr);

        System.out.println();
        System.out.println("排序后");
        for(Employee employee : employeeArr){
            System.out.println(employee.getName() + " id为 " + employee.getId() +  " 年龄为 " + employee.getAge());
        }


        AgeComparator compareAge = new AgeComparator();
        System.out.println();
        System.out.println("按年龄排序");
        Arrays.sort( employeeArr, compareAge);
        for(Employee employee : employeeArr){
            System.out.println(employee.getName() + " id为 " + employee.getId() +  " 年龄为 " + employee.getAge());
        }
        
    }
    
}
