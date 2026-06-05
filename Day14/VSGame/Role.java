package Day14.VSGame;
import java.util.Random;
public class Role {
    private String name ;
    private int blood ;
    private int attackPower ;

    public Role() {}

    public Role(String name, int blood, int attackPower) {
        this.name = name;
        this.blood = blood;
        this.attackPower = attackPower;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getBlood() {
        return blood;
    }

    public void setBlood(int blood) {
        this.blood = blood;
    }

    public int getAttackPower() {
        return attackPower;
    }

    public void setAttackPower(int attackPower) {
        this.attackPower = attackPower;
    }

    //谁攻击谁 方法的调用者攻击另一个的参数
    //(Role的意思是，接收一个Role类型对象引用) role就是传入的对象
    public int attack(Role role){
        Random r = new Random();
        int hurt = r.nextInt(attackPower)+1 ;

        int hp = role.getBlood() - hurt ;

        hp = hp < 0 ? 0 : hp ;
        //验证 三元运算符适合两种情况下的选择，比if简洁很多
        
        role.setBlood(hp);
        
        System.out.println(this.getName() + "打了" + role.getName() + " 造成了" + hurt + "点伤害" + role.getName() + " 还剩下" + hp + "HP值");
        
        return hp;
        //调用者的名字 被调用者的名字
    }
}