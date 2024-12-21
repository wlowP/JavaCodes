package wlow02_java_advance._0_Test;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class Main {
    public static void main(String[] args) throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        A b = new B();
        b.test();

        A c = new C();
        c.test();

        System.out.println("===================");

        for (Method method : c.getClass().getDeclaredMethods()) {
            System.out.println(method.getName());
        }
    }
}

class A {
    public void test() {
        Method test1;
        try {
            test1 = this.getClass().getMethod("test1");
            test1.invoke(this);
        } catch (NoSuchMethodException | IllegalAccessException | InvocationTargetException e) {
            e.printStackTrace();
        }
    }
}

class B extends A {
    public void test1() {
        System.out.println("B.test1");
    }

    public void test2() {
        System.out.println("B.test2");
    }
}

class C extends A {
    public void test1() {
        System.out.println("C.test1");
    }

    public void test2() {
        System.out.println("C.test2");
    }
}