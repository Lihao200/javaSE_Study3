package string;

public class StringDemo09 {
    /**
     * 字符串倒置
     * 比如有一个字符串 abcdefg
     * 输出的格式为 gfedcba
     * @param args
     */
    public static void main(String[] args) {
        String s1 = "abcdefg";
        String s2 = "";
        char[] ch1 = s1.toCharArray();
        for (int i = ch1.length-1; i >= 0; i--) {
            String s = String.valueOf(ch1[i]);
            s2 += s;
        }
        System.out.println(s2);
    }
}
