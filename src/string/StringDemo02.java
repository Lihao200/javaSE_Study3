package string;

/**
 * @author lihao
 * 常用的基础操作方法
 */

public class StringDemo02 {
    /**
     *char charAt(int index) // 返回指定索引处的 char 值
     * int indexOf(int ch) // 返回指定字符在此字符串中第一次出现处的索引
     * int indexOf(String str) // 返回指定子字符串在此字符串中第一次出现处的索引。
     * int indexOf(int ch,int fromIndex) // 返回在此字符串中第一次出现指定字符处的索
     * 引，从指定的索引开始搜索。
     * int indexOf(String str,int fromIndex) //返回指定子字符串在此字符串中第一次出现
     * 处的索引，从指定的索引开始。
     * 面试题： length、length()、size()的区别
     * 1. length:是数组的属性
     * 2. length():是字符串或者其他类的一个方法
     * 3. size():是集合或者其他类的一个长度
     * 课堂案例：
     * 从键盘输入一个字符串，统计这个字符串中的大写字母，小写字母及数字的个数
     * int lastIndexOf(int ch) // 返回指定字符在此字符串中最后一次出现处的索引。
     * // 返回指定字符在此字符串中最后一次出现处的索引，从指定的索引处开始进行反向搜索。
     * int lastIndexOf(int ch,int fromIndex)
     * // 返回指定子字符串在此字符串中最右边出现处的索引。
     * int lastIndexOf(String str)
     * // 返回指定子字符串在此字符串中最后一次出现处的索引，从指定的索引开始反向搜索。
     * int lastIndexOf(String str,int fromIndex)
     * // 返回一个新的字符串，它是此字符串的一个子字符串。
     * String substring(int start)
     * // 返回一个新字符串，它是此字符串的一个子字符串。
     * String substring(int start,int end)
     * int length() // 返回一个新字符串，它是此字符串的一个子字符串
     * @param args
     */
    public static void main(String[] args) {
        String str = "HelloWorld";
        System.out.println(str.charAt(2));

        System.out.println(str.indexOf('a'));

        System.out.println(str.indexOf('l'));

        System.out.println(str.indexOf("llo"));

        System.out.println(str.indexOf('W',2));

        System.out.println(str.indexOf("orl",7));

        System.out.println(str.lastIndexOf('l'));

        System.out.println(str.lastIndexOf('o',9));

        System.out.println(str.substring(5));

        System.out.println(str.substring(5,7));

        System.out.println(str.length());

    }

    //涉及到自动类型转换 调用indexOf 中的 int 时 如果传入的是char类型，会自动转化为int char的ASCII码->int

}
