package wlow03_datastruct_algorithm.test;

public class Main {
    public static void main(String[] args) {
        int capacity = 31;
        capacity = 1 << (int) (Math.log10(capacity) / Math.log10(2)) + 1;
        System.out.println("capacity = " + capacity);
    }
}
