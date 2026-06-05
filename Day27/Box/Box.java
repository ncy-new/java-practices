package Day27.Box;

/**
 * 一个简单的泛型盒子类
 * T 是类型参数，表示盒子可以存放任意类型的物品
 */
public class Box<T> {
    private T item;  // 盒子里的物品
    
    //添加一个构造方法，创建空盒子
    public Box() {
        // 在这里实现
        this.item = null ;
    }
    
    //添加一个带参数的构造方法
    public Box(T item) {
        // 在这里实现
        this.item = item ;
    }
    
    //将物品放入盒子
    public void put(T item) {
        // 在这里实现
        this.item = item;
    }
    
    //从盒子中取出物品
    public T take() {
        // 在这里实现
        this.item = null ;
        return item ;
    }
    
    //查看盒子里的物品（但不取出）
    public String peek() {
        // 在这里实现
        String s = this.item.toString();
        return s ;
    }
    
    //检查盒子是否为空
    public boolean isEmpty() {
        // 在这里实现
        if(item == null){
        return true;
        }else{
        return false;
        }
    }
    
    //显示盒子内容的信息
    public void show() {
        // 在这里实现
        System.out.println("盒子里有" + item.toString() + "(类型："+item.getClass().getSimpleName() + ")");
    }
}