package object;

public class demo1 {
    public static void main(String[] args) {
        User user1 = new User();
        User user2 = new User();
        User user3 = new User();
        System.out.println(user1.hashCode());
        System.out.println(user2.hashCode());
        System.out.println(user3.hashCode());
        System.out.println("============");
        System.out.println(user1.hashCode());

        System.out.println(user2 == user1);

        System.out.println(user2);
        System.out.println(user1);

        User user4 = user1;
        System.out.println(user4 == user1);
    }
}

class User{

}