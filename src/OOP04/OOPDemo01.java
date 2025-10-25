package OOP04;

import java.util.Scanner;

public class OOPDemo01 {
    public static void main(String[] args) {


        Calculate cal = null;


        Scanner sc = new Scanner(System.in);
        System.out.println("请输入运算符：");
        String op = sc.next();
        switch (op){
            case "+":
                cal = new Add(10,20);
                break;
            case "-":
                cal = new Sub(10,20);
                break;
            default:
                break;
        }

        System.out.println(cal.operation());
    }
}

abstract class Calculate{
    public double num1;
    public double num2;

    public Calculate(double num1,double num2){
        this.num1 = num1;
        this.num2 = num2;
    };

    public abstract double operation();

}

class Add extends Calculate{

    @Override
    public double operation(){
        return super.num1 + super.num2;
    }

    public Add(double num1,double num2){
        super(num1,num2);
    }
}

class Sub extends Calculate{

    @Override
    public double operation(){
        return num1 - num2;
    }

    public Sub(double num1, double num2){
        super(num1,num2);
    }
}
