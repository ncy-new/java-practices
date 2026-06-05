package Day22.Homework3;
import java.util.ArrayList;
public class Test {
    public static void main(String[] args) {
        
        ArrayList<Employee> employeeList = new ArrayList<>();

        employeeList.add(new Employee("张三",3000));
        employeeList.add(new Employee("李四",3500));
        employeeList.add(new Employee("王五",4000));
        employeeList.add(new Employee("赵六",4500));
        employeeList.add(new Employee("田七",5000));

        for(Employee employee : employeeList){

            if(employee.getName().equals("王五")){
                employee.setName("王小五");
            }

            if(employee.getName().equals("赵六")){
                employeeList.remove(employee);
            }

            if(employee.getName().equals("田七")){
                employee.setSalary(employee.getSalary() + 500);
            }

        }

        for(Employee employee : employeeList){
            System.out.println("姓名：" + employee.getName() + "工资：" + employee.getSalary());
        }
        
    }
}
