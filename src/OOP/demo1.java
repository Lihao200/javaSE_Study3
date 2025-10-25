package OOP;

public class demo1 {
    public static void main(String[] args) {
        Student student = new Student();
        student.printInfo();


    }
}

class Student {
    String name;
    int age;
    String className;
    String hobby;

    public void printInfo() {
        System.out.println("name: " + name + "\t age: " + age +
                "\t className: " + className + "\t hobby: " + hobby);
    }
}

