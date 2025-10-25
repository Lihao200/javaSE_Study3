package string;

import java.util.Locale;

public class StringDemo06 {
    /**
     * byte[] getBytes() ：将字符串转化为字节数组。
     * char[] toCharArray()： 将字符串转化为字符数组。
     * static String valueOf(char[] chs)： 返回 char 数组参数的字符串表示形式。
     * static String valueOf(int i) ：返回 int 参数的字符串表示形式。
     * String toLowerCase() ：将此 String 中的所有字符都转换为小写。
     * String toUpperCase() ：将此 String 中的所有字符都转换为大写。
     * String concat(String str)： 将指定字符串连接到此字符串的结尾。
     *
     * @param args
     */
    public static void main(String[] args) {
        String s1 = "aaBBccDDeeFF12345";
        byte[] bys = s1.getBytes();
        System.out.println(bys);
        for (byte b : bys){
            System.out.println(b + ":" + (char)b);
        }
        System.out.println("**********************");
        char[] ch = s1.toCharArray();
        System.out.println(ch);
        for (char c : ch){
            System.out.println(c + ":" + (int)c);
        }

        System.out.println(String.valueOf(ch));
        System.out.println(String.valueOf(97));
        System.out.println(":" + 97);

        System.out.println(s1.toLowerCase());
        System.out.println(s1.toUpperCase());

        System.out.println(s1.concat("666"));

        System.out.println(s1 + "666");

    }
}
