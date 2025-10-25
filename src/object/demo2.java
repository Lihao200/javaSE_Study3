package object;

public class demo2 {
    public static void main(String[] args) {
        Car car = new Car();
        Object o1 = new Car();
        Class c1 = car.getClass();
        Class c2 = o1.getClass();

        System.out.println(c1);
        System.out.println(c2);
        System.out.println(c1.getName());
        System.out.println(c2.getName());
        System.out.println(c1 == c2);


    }
}

class Car {

}