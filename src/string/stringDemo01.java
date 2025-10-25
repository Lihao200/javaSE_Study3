package string;

public class stringDemo01 {
    public static void main(String[] args) {
        String name1 = "lihao1";
        System.out.println(name1);

        String name2 = new String();
        System.out.println(name2);

        String name3 = new String("lihao3");
        System.out.println(name3);

        char[] c1 = {'a','b','c'};
        String name4 = new String(c1);
        System.out.println(name4);

        byte[] b1 = "abc".getBytes();
        String name5 = new String(b1);
        System.out.println(name5);


        String name6 = new String(c1,1,2);
        System.out.println(name6);



//        int[] i1 = {1,2,3};
//        String name7 = new String(i1,0,1);
//        System.out.println(name7);  //错误写法






    }
}
