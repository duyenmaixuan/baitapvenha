package Bai3.bai4;
public class Main {
    public static void main(String[] args) {
        MyTime t1 = new MyTime();
        System.out.println("Default:" + t1);
        MyTime t2 = new MyTime(23, 59 , 59);
        System.out.println("t2: " + t2);
        System.out.println("nextSecond: " + t2.nextSecond());
        System.out.println("previousSecond:" + t2.previousSecond());
        t2.setTime(14,0,0);
        System.out.println("previousMinute:" + t2.previousMinute());
        System.out.println("nextHour:" + t2.nextHour());
        System.out.println("Getters: " + t2.nextHour() + ":" + t2.getMinute() + ":" + t2.getSecond());
        t2.setHour(8);
        t2.setMinute(5);
        t2.setSecond(9);
        System.out.println("After setters: " + t2);
        try {
            new MyTime(24,0,0);
        }
        catch (IllegalArgumentException e) {
            System.out.println("Caught expected error: " + e.getMessage());
        }
    }
}
