package OOP05;

public class PersonC implements Person{


    @Override
    public void use (Phone phone) {
        phone.dailup();
    }

    @Override
    public void use (Play play) {
        play.play();
    }

    @Override
    public void use (MobileIm mobileIm) {
        mobileIm.play();
        mobileIm.dailup();
    }



}
