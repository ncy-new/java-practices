package Day28.EmployeeManagement;

// 2. 💡 任务：定义 Manager 类继承 Employee
class Manager extends Employee {
    private double bonus;

    public Manager(String name, double salary, String hireDateStr, double bonus) {
        // 💡 补全代码：调用父类构造器
        super(name, salary, hireDateStr);
        this.bonus = bonus;
    }

    @Override
    public void showInfo() {
        // 💡 补全代码：打印信息，工资部分要显示 (基本工资 + 奖金) 的总额

        double total = getSalary() + bonus;
        System.out.print("[经理] ");
        // 你可以尝试直接调用 super.showInfo() 或者重写逻辑
        super.showInfo();
        //System.out.println("ID: " + id + " | 姓名: " + name + " | 工资: " + salary + " | 工龄: " + getWorkYears() + "年");
        System.out.println("总收入: " + total);
    }
}
