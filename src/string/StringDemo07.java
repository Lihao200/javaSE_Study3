package string;

public class StringDemo07 {
    /**
     * 将一个字符串的首字母转换为大写，其他字母转换为小写，同时将每个字符使用_ 下划线分割开
     * 分析：
     * 原字符串：helloWorldHahahaA
     * 转换后的字符串：H_e_l_l_o_w_o_r_l_d_h_a_h_a_h_a_a
     * 思路：
     * 第一种思路：
     * 1.将字符串转换为字符数组
     * 2.变量字符数组
     * 3.判断如果i=0 将字符转换为大写 然后拼接_
     * 4.如果i!=0 将字符转换为小写 如果i != length-1 拼接_
     *
     * @param args
     */
    public static void main(String[] args) {
        String str = new String("helloWorldHahahaA");
        char[] ch1 = str.toCharArray();
        String result = "";
        for (int i = 0; i < ch1.length; i++){
            char c = ch1[i];
            String s = String.valueOf(c);
            if(i==0){
                result = result + s.toUpperCase();
                result = result + "_";
            }
            else if(i==ch1.length-1){
                result = result + s.toLowerCase();
            }
            else{
                result = result + s.toLowerCase();
                result = result + "_";
            }
        }
        System.out.println(str);
        System.out.println(result);

        String first = str.substring(0,1).toUpperCase();
        String other = str.substring(1).toLowerCase();
        System.out.println(first.concat(other));


    }
}
