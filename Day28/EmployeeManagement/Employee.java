package Day28.EmployeeManagement;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

// 1. 定义员工基类
class Employee implements Comparable<Employee>{

    private static int nextId = 1001; 
    // 静态变量实现自动编号

    private final int id;
    private String name;
    private double salary;
    private LocalDate hireDate;

    // 构造代码块：无论调用哪个构造器，都自动分配 ID
    {
        this.id = nextId++;
    }

    public Employee(String name, double salary, String hireDateStr) {
        this.name = name;
        this.salary = salary;
        // 提示：使用 LocalDate.parse("2023-10-01") 转换字符串
        this.hireDate = LocalDate.parse(hireDateStr);
    }

    // 计算工龄的方法
    public long getWorkYears() {
        // 💡 补全代码：计算 hireDate 到现在 (LocalDate.now()) 隔了多少年

        return ChronoUnit.YEARS.between(hireDate, LocalDate.now());
    }

    public void showInfo() {
        System.out.println("ID: " + id + " | 姓名: " + name + " | 工资: " + salary + " | 工龄: " + getWorkYears() + "年");
    }

    // Getter 方法 (省略部分...)
    public double getSalary() { return salary; }

    @Override
    public int compareTo(Employee other){

        return this.hireDate.compareTo(other.hireDate) ;
        
    }
}
