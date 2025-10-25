package OOP3;
public class oopdemo3{
    /**
     * 完成如下功能
     a.设计一个表示二维平面上点的类Point，包含有表示坐标位置的protected 类型的
     成员变量x 和y，获取和设置x 和y 值的public 方法。
     b.设计一个表示二维平面上圆的类Circle，它继承自类Point，还包含有表示圆半径
     的protected 类型的成员变量r、获取和设置r 值的public 方法、计算圆面积的public
     方
     法。
     c.设计一个表示圆柱体的类Cylinder，它继承自类Circle，还包含有表示圆柱体高的
     protected 类型的成员变量h、获取和设置h 值的public 方法、计算圆柱体体积的
     public
     方法。
     d.建立Cylinder 对象，输出其轴心位置坐标、半径、面积、高及其体积的值。
     * @param args
     */
    public static void main(String[ ] args) {
        Cylinder c = new Cylinder();
        c.x = 1;
        c.y = 1;
        c.r = 2;
        c.h = 2;
        System.out.println("圆心点的底坐标是(" +c.getX() + ","+c.getY()+")");
        System.out.println("圆的半径是：" + c.getR());
        System.out.println("圆的面积是：" + c.getArea());
        System.out.println("圆柱体的体积是:" + c.getVolume());
    }
}
/**
 * a.设计一个表示二维平面上点的类Point，包含有表示坐标位置的protected 类型的
 成员变量x 和y，获取和设置x 和y 值的public 方法。
 * @author dpb
 *
 */
class Point{
    protected int x;
    protected int y;
    public int getX() {
        return x;
    }
    public void setX(int x) {
        this.x = x;
    }
    public int getY() {
        return y;
    }
    public void setY(int y) {
        this.y = y;
    }
}
/**
 * b.设计一个表示二维平面上圆的类Circle，它继承自类Point，还包含有表示圆半径
 的protected 类型的成员变量r、获取和设置r 值的public 方法、计算圆面积的public 方
 法。
 * @author dpb
 *
 */
class Circle extends Point{
    protected int r;
    public int getR() {
        return r;
    }
    public void setR(int r) {
        this.r = r;
    }
    /**
     * 获取圆面积的方法
     * pi*r*r
     * @return
     */
    public double getArea(){
        return Math.PI * this.r * this.r;
    }
}
/**
 * c.设计一个表示圆柱体的类Cylinder，它继承自类Circle，还包含有表示圆柱体高的
 protected 类型的成员变量h、获取和设置h 值的public 方法、计算圆柱体体积的public
 方法。
 * @author dpb
 *
 */
class Cylinder extends Circle {
    protected int h;

    public int getH() {
        return h;
    }

    public void setH(int h) {
        this.h = h;
    }

    /**
     * 计算圆柱体 体积的方法
     * 面积*高
     *
     * @return
     */
    public double getVolume() {
        return super.getArea() * this.h;
    }
}