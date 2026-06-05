package Day28.EmployeeManagement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CompanyApp {
    public static void main(String[] args) {
        List<Employee> list = new ArrayList<>();

        // 3. 添加数据
        list.add(new Employee("小明", 5000, "2020-05-20"));
        list.add(new Manager("老张", 12000, "2015-01-10", 5000));

        ///list.sort(null);
        // 传 null 表示使用 Employee 类自带的 compareTo 逻辑
        //sort里面传递的是比较器，如果list里面有比较逻辑，那么null作用如上所示

        Collections.sort(list);

        // 4. 遍历并打印
        for (Employee e : list) {
            e.showInfo(); // 这里体现了多态
        }
    }
}