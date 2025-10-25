package OOP3;

public class oopdemo02 {
    public static void main(String[] args) {
        Son son1 = new Son();
        Son son2 = new Son();
        Son son3 = new Son();
    }
}

class father{
    static{
        System.out.println("父类静态代码块");
    }

    public father(){
        System.out.println("父类构造方法");
    }
}

class  Son extends father{
    static{
        System.out.println("子类静态代码块");
    }

    public Son(){
        System.out.println("子类构造方法");
    }
}
