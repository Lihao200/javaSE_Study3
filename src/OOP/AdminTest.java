package OOP;

public class AdminTest {
    public static void main(String[] args) {
        Administrator admin = new Administrator();
        admin.password = "123";
        admin.userName = "zhangsan";
        System.out.println(admin.password + " " + admin.userName);
        System.out.println(admin.login());
        Administrator root = new Administrator();
        root.userName = "lisi";
        root.password = "111";

    }
}
