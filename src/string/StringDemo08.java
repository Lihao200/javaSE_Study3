package string;

public class StringDemo08 {
    /**
     * String replace(char old,char new) ：替换功能。
     * String replace(String old,String new) ：替换功能。
     * String trim()：去除字符串两空格。
     * int compareTo(String str) ：按字典顺序比较两个字符串。
     * int compareToIgnoreCase(String str)：按字典顺序比较两个字符串，忽略大小写。
     * public String[] split(String regex)：分隔字符串成字符数组。
     *
     * @param args
     */
    public static void main(String[] args) {
        String str = "HelloWorld";

        System.out.println(str.replace('o','z'));

        System.out.println(str.replace("World","lihao"));

        System.out.println(str.replace("abc","aaa"));

        String str2 = " 123 s asf adf23 s a ";

        System.out.println(str2);
        System.out.println(str2.trim());

        String s1 = "aaba";
        String s2 = "aabd";

        System.out.println( s1.compareTo(s2));

        System.out.println("abDe".compareToIgnoreCase("ABDE"));

        String s3 = "ab,ed,sss,dsf,sfaas,dfssd";
        String[] s4 = s3.split(",");
        for(String s : s4){
            System.out.print(s + " ");
        }


    }
}
