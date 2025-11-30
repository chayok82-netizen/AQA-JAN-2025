package org.prog.poly.homework;


public class IOSPhone implements IPhone {

    @Override
    public void call() {
        System.out.println("iOS: звонок через eSIM");
    }

    @Override
    public void unlock() {
        System.out.println("iOS: разблокировка через Face ID");
    }
}


