package string;

import java.util.Scanner;

public class StringDemo05 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String password = null;
        int flag = 0;
        System.out.println("输入密码: ");
        for(int i =0;i<5;i++){
            password = input.next();
            if(password.equals("123456")){
                System.out.println("密码正确");
                flag = 1;
                break;
            }
            System.out.println("请再输入一次：");
        }
        if(flag == 0){
            System.out.println("账户已经锁定");
        }
    }
}
