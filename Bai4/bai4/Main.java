package Bai4.bai4;
public class Main {
    public static void main(String[] args) {
        Point p1 = new Point(2.5f, 3.5f);
        System.out.println(p1);
        MovablePoint mp1 = new MovablePoint(1.0f, 2.0f, 0.5f, 0.5f);
        System.out.println(mp1);
        mp1.move();
        System.out.println(mp1);
    }
}
