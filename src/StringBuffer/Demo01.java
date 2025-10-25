package StringBuffer;

public class Demo01 {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer();
        System.out.println(sb.capacity());

        StringBuffer sb1 = new StringBuffer('a');
        System.out.println(sb1.capacity() + sb1.toString());

        StringBuffer sb2 = new StringBuffer("a");
        System.out.println(sb2.capacity() + ":" + sb2.toString());

        StringBuffer sb3 = new StringBuffer("hello");
        System.out.println(sb3.capacity() + ":" + sb3.toString());

        StringBuffer sb4 = new StringBuffer(40);
        System.out.println(sb4.capacity() + ":" + sb4.toString());




    }
}
