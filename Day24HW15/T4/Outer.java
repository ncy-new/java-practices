package Day24HW15.T4;

class Outer {
    //Outer是类 要调用方法 所以method必须是静态
    //method继续调用show()方法，所以method也需要是类
    //所以使用匿名内部类,method要实现Inter
    public static Inter method(){

        //返回的对象是Inter接口，所以Outer.method 实际上是类调用了方法
        //返回一个接口类，而且只有Inter有show()方法 所以返回接口作为对象才能调用show方法

        return new Inter(){

            @Override
            //不能静态定义 因为这个show需要对象调用，是一个实例方法
            public void show(){
                System.out.println("HelloWorld");
            }

        };

    }
    
    
    
}
