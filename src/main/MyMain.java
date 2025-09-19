package main;

import derived.MyClass;
import derived.TwoClass;
import myinterfaces.Interface1;
import myinterfaces.Interface2;

public class MyMain {
    public static void main(String[] args) {
        MyClass object1 = new MyClass();

        object1.print();
        object1.show();
        object1.myAge();

        TwoClass twoClass = new MyClass();

        twoClass.print();
        new TwoClass().print();
        Interface2.info();

    }
}
