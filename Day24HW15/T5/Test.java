package Day24HW15.T5;

public class Test {
    public static void main(String[] args) {
        //在测试类Test中创建B的对象b，并调用成员方法methodB

        InterB b = new InterB() {
            @Override
            public void showB(){
                System.out.println("B接口的showB方法正在被调用");
            }
        };

        b.showB();
    }
}