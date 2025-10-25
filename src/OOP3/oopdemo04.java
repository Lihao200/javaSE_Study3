package OOP3;


public class oopdemo04 {
    public static void main(String[] args) {
        Pet pet = new Dog();
        Pet pet2 = new Penguin();
        Master master = new Master();
        master.play(pet);
        master.play(pet2);
    }

}

class Master{
    public void play(Pet pet) {
        if(pet instanceof Dog){
            Dog dog = (Dog)pet;
            dog.frisbee();
        }
        else{
            Penguin penguin = (Penguin)pet;
            penguin.fly();
        }


    }

}

class Pet {
    public void eat () {
        System.out.println("eat.....");
    }
}

class Dog extends Pet{
    public void frisbee() {
        System.out.println("狗狗在玩飞盘.....");
    }
}

class Penguin extends Pet{
    public void fly() {
        System.out.println("企鹅在飞.....");
    }
}