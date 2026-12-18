package bai2.bai2_6;
public class Testmain {
    public static void main(String[] args) {
        Mypoint p1 = new Mypoint();
        System.out.println(p1);
        p1.setX(8);
        p1.setY(6);
        System.out.println("x is: " + p1.getX());
        System.out.println("y is: " + p1.getY());
        p1.setXY(3, 0);
        System.out.println(p1.getXY()[0]);
        System.out.println(p1.getXY()[1]);
        System.out.println(p1);
        Mypoint p2 = new Mypoint(0, 4);
        System.out.println(p2);
        System.out.println(p1.distance(p2));
        System.out.println(p2.distance(p1));
        System.out.println(p1.distance(5, 6));
        System.out.println(p1.distance());
        Mypoint[] points = new Mypoint[10];
        for (int i = 0; i < points.length; i++) {
            points[i] = new Mypoint(i + 1, i + 1);
        }
        for (int i = 0; i < points.length; i++) {
            System.out.println(points[i]);
        }
    }
}