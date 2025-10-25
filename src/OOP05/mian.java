package OOP05;

public class mian {
    public static void main(String[] args) {
        Person person = new PersonC();
        person.use(new Phone());
        person.use(new MobileIm());
        person.use(new Play());
    }

}

class person{
    public person (){
        super();
    }
}