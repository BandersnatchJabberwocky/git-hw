package main.java;

public class EncDemo {
    public    int publicField    = 1;
    protected int protectedField = 2;
    int packageField   = 3;
    private   int privateField   = 4;

    public    void publicMethod()    { System.out.println("publicMethod"); }
    protected void protectedMethod() { System.out.println("protectedMethod"); }
    void packageMethod()   { System.out.println("packageMethod"); }
    private   void privateMethod()   { System.out.println("privateMethod"); }

    // «мостик» к private
    public void callPrivate() {
        privateMethod();
        System.out.println("privateField = " + privateField);
    }
}
