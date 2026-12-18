package Bai1.bai1_3;
public class Testmain {
    public static void main(String[] args) {
        Rectangle r1 = new Rectangle(1.2f, 3.4f);
        System.out.println(r1);
        Rectangle r2 = new Rectangle();
        System.out.println(r2);
        r1.setLength(5.6f);
        r1.setWidth(7.8f);
        System.out.println(r1);
        System.out.println("Chiều dài là: " + r1.getLength());
        System.out.println("Chiều rộng là: " + r1.getWidth());
        System.out.printf("Diện tích là: %.2f%n", r1.getArea());
        System.out.printf("chu vi là: %.2f%n",r1.getPerimeter());
}
}
