package bai2.bai2_7;
import bai2.bai2_6.Mypoint;
import java.util.Arrays;
public class Testmain {
    public static void main(String[] args) {
        MyLine line1 = new MyLine(0, 0, 3, 4);
        System.out.println("Line1:" + line1);
        System.out.println("Length:" + line1.getLength());
        System.out.println("Gradient (rad):" + line1.getGradient());
        Mypoint p1 = new Mypoint(1, 2);
        Mypoint p2 = new Mypoint(4, 6);
        MyLine line2 = new MyLine(p1, p2);
        System.out.println("\nLine2: " + line2);
        System.out.println("Begin point: " + line2.getBegin());
        System.out.println("End point: " + line2.getEnd());
        line2.setBegin(new Mypoint(2, 2));
        line2.setEnd(new Mypoint(5, 2));
        System.out.println("After setBegin/ getBegin: " + line2);
        line1.setBeginX(1);
        line1.setBeginY(1);
        line1.setEndX(4);
        line1.setEndY(5);
        System.out.println("\nLine1 after setBeginX/Y & setEndX/Y: " + line1);
        System.out.println("BeginX= " + line1.getBeginX() + ",BeginY=" + line1.getBeginY());
        System.out.println("EndX= " + line1.getEndX() + ",EndY" + line1.getEndY());
        line1.setBeginXY(10, 20);
        line1.setEndXY(30, 40);
        System.out.println("\nLine1 after setBeginXY" + line1);
        System.out.println("BeginXY= " + Arrays.toString(line1.getBeginXY()));
        System.out.println("EndXY= " + Arrays.toString(line1.getEndXY()));
    }
}


