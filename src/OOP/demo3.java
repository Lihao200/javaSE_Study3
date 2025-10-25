package OOP;

public class demo3 {

    public static void main(String[] args) {
        PersonBean p1 = new PersonBean("张三1");
        PersonBean p2 = new PersonBean("张三2");
        PersonBean p3 = new PersonBean("张三3");

        p1.show();
        p2.show();
        p3.show();

    }
}

class PersonBean{
    private String name;

    public static String country;

    public PersonBean() {

    }

    public PersonBean(String name) {
        this.name = name;
        System.out.println("有参的构造方法...");
    }


    static{
        //静态代码块
        System.out.println("静态代码块执行了...");
        country = "中国";

    }

    {
        //构造代码块
        System.out.println("构造代码块....");
    }

    public void show() {
        {
            //局部代码块
            int i = 10;
            System.out.println(i);
        }
        {
            //System.out.println(i);
            //会报错
        }
        System.out.println("name=" + name + " country=" + country);
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

//
/*

 */
