package wlow03_datastruct_algorithm.test;

public class Main {
    public static void main(String[] args) {
        System.out.println(sum(5000000, 0));
    }

    static int sum(int n, int accumulator) {
        if (n == 1) {
            return 1 + accumulator;
        }
        return sum(n - 1, n + accumulator);
    }
}
