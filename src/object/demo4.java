package object;

public class demo4 {
    public static void main(String[] args) throws CloneNotSupportedException{
        PersonNew person = new PersonNew("张三", 18);
        PersonNew person1 = person.clone();
        System.out.println(person);
        System.out.println(person1);
        System.out.println(person == person1);
        System.out.println(person.equals(person1));



        

    }

}
class PersonNew implements Cloneable{
    private String name;
    private int age;
    public PersonNew(String name, int age) {
        this.name = name;
        this.age = age;
    }
    public PersonNew() {
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public PersonNew clone() throws CloneNotSupportedException{
        return (PersonNew) super.clone();
    }
}
