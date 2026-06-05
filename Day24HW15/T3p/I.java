package Day24HW15.T3p;

public class I {
    
    // 将 iplay 声明为静态字段，以便在静态 main 方法中使用
    static IPlay iplay = new IPlay(){
        @Override
        public void playGame(){
            System.out.println("我在玩游戏");
        }
    };
    
    public static void main(String[] args) { // <-- 放入 main 方法
        iplay.playGame(); // 现在语句在一个方法内部了
    }

}
