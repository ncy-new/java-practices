package Day24HW15.T5;

    //目标：调用成员方法methodB
class B {
    InterB b;
    //创建了一个接口的对象

    public B(InterB b){
        this.b = b;
    }
    //这个直接调用了一个方法 把b接口传入到B方法 b接口是被调用的

    public void methodB(){
        b.showB();		
    }
}
