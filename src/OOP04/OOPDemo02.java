package OOP04;

public class OOPDemo02 {
    public static void main(String[] args) {
        Heshang swk = new Swk();
        swk.chizhai();
        swk.nianfu();
        swk.qujing();
        ((Swk)swk).chuyao();

        Heshang zbj = new Zbj();
        zbj.chizhai();
        zbj.nianfu();
        zbj.qujing();
        ((Zbj)zbj).qianma();

        Heshang shs = new Shs();
        shs.chizhai();
        shs.nianfu();
        shs.qujing();
        ((Shs)shs).tiaoxingli();

    }
}

abstract class Heshang {
    public abstract void chizhai();
    public abstract void nianfu();
    public abstract void qujing();
}

class Swk extends Heshang{
    @Override
    public void chizhai() {
// TODO Auto-generated method stub
        System.out.println("孙悟空 吃斋");
    }
    @Override
    public void nianfu() {
// TODO Auto-generated method stub
        System.out.println("孙悟空 念佛");
    }
    @Override
    public void qujing() {
// TODO Auto-generated method stub
        System.out.println("孙悟空 取经");
    }
    public void chuyao(){
        System.out.println("孙悟空 打妖怪");
    }
}
class Zbj extends Heshang{
    @Override
    public void chizhai() {
// TODO Auto-generated method stub
        System.out.println("猪八戒 吃斋");
    }
    @Override
    public void nianfu() {
// TODO Auto-generated method stub
        System.out.println("猪八戒 念佛");
    }

    @Override
    public void qujing() {
// TODO Auto-generated method stub
        System.out.println("猪八戒 取经");
    }
    public void qianma(){
        System.out.println("猪八戒 牵马");
    }
}
class Shs extends Heshang{
    @Override
    public void chizhai() {
// TODO Auto-generated method stub
        System.out.println("沙和尚 吃斋");
    }
    @Override
    public void nianfu() {
// TODO Auto-generated method stub
        System.out.println("沙和尚 念佛");
    }
    @Override
    public void qujing() {
// TODO Auto-generated method stub
        System.out.println("沙和尚 取经");
    }
    public void tiaoxingli(){
        System.out.println("沙和尚 挑行李");
    }
}

