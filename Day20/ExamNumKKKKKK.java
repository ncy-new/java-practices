package Day20;

import java.util.Random;

public class ExamNumKKKKKK {
    
    // 方法：随机生成一个大写或小写字母
    public static char generateRandomLetter(Random r) {
        // 随机决定生成大写 (0) 还是小写 (1)
        int type = r.nextInt(2); 
        
        if (type == 0) { // 生成大写字母 'A' (65) 到 'Z' (90)
            // r.nextInt(26) 生成 0 到 25
            return (char) ('A' + r.nextInt(26)); 
        } else { // 生成小写字母 'a' (97) 到 'z' (122)
            // r.nextInt(26) 生成 0 到 25
            return (char) ('a' + r.nextInt(26)); 
        }
    }

    public static void main(String[] args) {
        Random r = new Random();
        final int TOTAL_LENGTH = 5;
        char[] chs = new char[TOTAL_LENGTH];
        
        // 1. 生成 4 个随机字母
        for (int i = 0; i < 4; i++) {
            chs[i] = generateRandomLetter(r);
        }

        // 2. 生成 1 个随机数字
        // r.nextInt(10) 生成 0 到 9
        char randomDigit = (char) ('0' + r.nextInt(10)); 
        chs[4] = randomDigit; // 暂时将数字放在数组的最后一个位置

        // 3. 打乱数组顺序（Fisher-Yates 洗牌算法）
        // 目的是将数字随机地插入到字母序列中
        
        char temp;
        // 遍历数组，将每个元素与一个随机位置的元素交换
        for (int i = 0; i < TOTAL_LENGTH; i++) {
            // 随机索引应该在 [i, TOTAL_LENGTH - 1] 的范围内
            // 但您的原逻辑是 [0, TOTAL_LENGTH - 1]，也可以接受，只是效率略低，但逻辑上更简单。
            // 修正为您原有的逻辑，但修正范围：r.nextInt(TOTAL_LENGTH) 得到 0 到 4
            int index = r.nextInt(TOTAL_LENGTH); 
            
            // 交换 chs[i] 和 chs[index]
            temp = chs[i];
            chs[i] = chs[index];
            chs[index] = temp;
        }

        // 4. 转换为字符串并打印
        String result = new String(chs);
        System.out.println("生成的验证码: " + result);
    }
}