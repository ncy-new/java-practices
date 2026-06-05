package Day14.VSGame;

public class VSGame{
    public static void main(String[] args){
        Role role1 = new Role("漩涡鸣人",100 , 20);
        Role role2 = new Role("宇智波佐助",80 ,20);

        //回合制游戏设置
        while(true){

            role1.attack(role2);

            if(role2.getBlood() == 0){
                System.out.println(role1.getName() + "打败了" + role2.getName());
                break ;
            }

            role2.attack(role1);
            if(role1.getBlood() == 0){
                System.out.println(role2.getName() + "打败了" + role1.getName());
                break ;
            }
        }
    }
}