package string;

import java.util.Scanner;

public class StringDemo03 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("输入一个字符串：");
        String str = input.next();
        int BigCount = 0;
        int SmallCount = 0;
        int NumCount = 0;
        for(int i = 0; i <str.length(); i++){
            char ch = str.charAt(i);
            if(ch >= 'a' && ch <= 'z')
                SmallCount++;
            else if(ch >= 'A' && ch <= 'Z')
                BigCount++;
            else if (ch >= '0' && ch <= '9')
                NumCount++;
        }
        System.out.println("大写字母的个数：" + BigCount);
        System.out.println("小写字母的个数：" + SmallCount);
        System.out.println("数字的个数：" + NumCount);
    }
}
