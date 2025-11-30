package org.prog.poly.homework;

public class PolyHomework {

    public static void main(String[] args) {
        IPhone android = new AndroidPhone();
        IPhone ios = (IPhone) new IOSPhone();

        usePhone(android);
        usePhone(ios);
    }

    public static void usePhone(IPhone iPhone) {
        iPhone.unlock();
        iPhone.call();
    }
}


