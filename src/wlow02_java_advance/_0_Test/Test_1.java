package wlow02_java_advance._0_Test;

public class Test_1 {
    public static void main(String[] args) {
        B b = new B();
        C c = new C();

        test(c);
    }

    public static void test(A a) {
        A x = (B) a;
    }
}

