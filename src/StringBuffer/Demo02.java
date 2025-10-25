package StringBuffer;

public class Demo02 {
    /**
     * StringBuffer中的操作
     * @param args
     */
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer();
        sb.append("hello");
        sb.append("world");
        sb.append("lihao");
        String str = sb.toString();
        System.out.println(str);

        sb.append("a").append("b").append("c");
        System.out.println(sb.toString());

        sb.insert(5,"你好啊");
        System.out.println(sb);

        sb.deleteCharAt(4);
        System.out.println(sb);

        sb.delete(3,9);
        System.out.println(sb);

        sb.replace(0,4,"x");
        System.out.println(sb.toString()); //左闭右开
    }
}
