package main.java;

public class EncDemo1 extends EncDemo {
    void accessProtected() {
        protectedMethod();
        System.out.println("protectedField = " + protectedField);
    }
}
