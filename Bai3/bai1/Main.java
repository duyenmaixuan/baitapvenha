package Bai3.bai1;
public class Main {
    public static void main(String[] args){
        MyComplex c1 = new MyComplex();
        MyComplex c2 = new MyComplex(3.0 , 4.0);
        MyComplex c3 = new MyComplex(5.0, 0.0);
        MyComplex c4 = new MyComplex(0.0, -2.0);
        System.out.println("c1 mặc định: " + c1);
        System.out.println("c2 khởi tạo: " + c2);
        c1.setValue(1.5, 2.5);
        System.out.println("c1 sau setValue: real=" + c1.getReal() + ",imag" + c1.getImag());
        c1.setReal(2.0);
        c1.setImag(3.0);
        System.out.println("c1 sau setReal/setImag: " + c1);
        System.out.println("c3 là số thực thuần túy?" + c3.isReal());
        System.out.println("c4 là số ảo thuần túy?" + c4.Imaginary());
        System.out.println("c2 bằng(3.0,4.0)?" + c2.equals(3.0,4.0));
        System.out.println("c2 bằng c1?" + c2.equals(c1));
        System.out.println("Độ lớn của c2 (3 +4i)" + c2.magnitude());
        MyComplex sumNew = c1.addNew(c2);
        System.out.println("c1 + c2(addNew): " +sumNew + "| c1 không đổi:" +c1);
        c1.add(c2);
        System.out.println("c1 sau khi addInto(c2):" +c1);
    }
}
