package org.prog.poly.homework;

import org.prog.poly.homework.IPhone;

public class AndroidPhone implements IPhone {

    @Override
    public void call() {
        System.out.println("Android: Phone call");
    }

    @Override
    public void unlock() {
        System.out.println("Android: unlock");
    }
}



