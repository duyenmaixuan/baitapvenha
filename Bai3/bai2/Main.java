package Bai3.bai2;

public class Main {
    public static void main(String[] args){
        Mypolynomial p1 = new Mypolynomial(1.1, 2.2, 3.3);
        Mypolynomial p2 = new Mypolynomial(1.2, 3.4, 5.6, 7.8);
        System.out.println("p1 = " + p1 + ", deg = " + p1.getDegree());
        System.out.println("p2 = " + p2 + ", deg = " + p2.getDegree());
        System.out.println("p1(2.0) = " + p1.evaluate(2.0));
        Mypolynomial sum = new Mypolynomial(1.1, 2.2, 3.3).add(p2);
        System.out.println("p1 + p2 = " + sum);
        Mypolynomial prod = p1.multiply(p2);
        System.out.println("p1 * p2 = " + prod);
    }
}
