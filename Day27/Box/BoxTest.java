package Day27.Box;

public class BoxTest {
    public static void main(String[] args) {
        System.out.println("=== 测试1：存放字符串 ===");
        // 创建一个存放字符串的盒子
        Box<String> stringBox = new Box<>();
        stringBox.put("Hello");
        stringBox.show();
        
        System.out.println("\\n=== 测试2：存放整数 ===");
        // 创建一个存放整数的盒子
        Box<Integer> intBox = new Box<>(100);  // 使用带参数的构造方法
        intBox.show();
        
        System.out.println("\\n=== 测试3：取出物品 ===");
        String item = stringBox.take();
        System.out.println("取出的物品: " + item);
        System.out.println("现在盒子是否为空? " + stringBox.isEmpty());
        
        System.out.println("\\n=== 测试4：查看但不取出 ===");
        intBox.put(200);
        System.out.println("查看物品: " + intBox.peek());
        System.out.println("查看后盒子是否为空? " + intBox.isEmpty());
        
        System.out.println("\\n=== 测试5：存放自定义对象 ===");
        class Student {
            String name;
            int age;
            
            Student(String name, int age) {
                this.name = name;
                this.age = age;
            }
            
            @Override
            public String toString() {
                return name + "(" + age + "岁)";
            }
        }
        
        Box<Student> studentBox = new Box<>();
        studentBox.put(new Student("小明", 18));
        studentBox.show();
    }
}
