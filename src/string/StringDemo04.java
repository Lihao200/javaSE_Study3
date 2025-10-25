package string;


import java.sql.SQLOutput;
import java.util.Arrays;

public class StringDemo04 {
    /**
     * 返回结果为boolean类型的方法
     * boolean isEmpty()：判断字符串是否为空。 "" 而不能判断是否是null
     * boolean equals(Object obj)：将此字符串的内容与指定的对象比较,区分大小写。
     * boolean equalsIgnoreCase(String str)：将此 String 与另一个 String 比较,忽略大
     * 小写。
     * boolean contains(String str)：判断字符串中是否包含方法传入的字符串。
     * boolean startsWith(String str)：判断字符串是否以某个指定的字符串开头。
     * boolean endsWith(String str)：判断字符串是否以某个指定的字符串结尾。
     *
     * @param args
     */
    public static void main(String[] args) {
        String str = "HelloWorld123";
        String str1 = null;
        String str2 = "";

        System.out.println(str.isEmpty());

        System.out.println(str2.isEmpty());

        if ("".equals(str1) || str1 == null) {
            System.out.println("str1 为空");
        }

        if (!"".equals(str) && str != null) {
            System.out.println("str1 不为空");
        }

        String str3 = "abC";
        String str4 = "Abc";

        System.out.println(str3.equals(str4));

        System.out.println(str3.equalsIgnoreCase(str4));

        System.out.println(str.contains("1234"));

        System.out.println(str.startsWith("ello"));

        System.out.println(str.endsWith("23"));


    }
}
