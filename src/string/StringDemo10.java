package string;


/**
 * byte short int long
 * float double
 * char
 * boolean
 * <p>
 * class
 * interface
 * Array
 * Enum
 */
public class StringDemo10 {
    /**
     * 获取输入字符串中要找的字符串的个数
     * 输入一个原始的字符串： 我的祖国是中国，我在中国长沙，我是一个中国人，欢迎大家来到
     * 中国
     * 查找 中国 在上面的字符串中出现的次数
     *
     * @param args
     */
    public static void main(String[] args) {
        String s =  "我的祖国是中国，我在中国长沙，我是一个中国人，欢迎大家来到中国";
        String find = "中国";
        int count = 0;
        int index = 0;
        while((index = s.indexOf(find,index)) != -1 ){
            count++;
            index++;
        }
        System.out.println(count);
    }
}
