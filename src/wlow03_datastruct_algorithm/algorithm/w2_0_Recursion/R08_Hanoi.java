package wlow03_datastruct_algorithm.algorithm.w2_0_Recursion;

import java.util.ArrayDeque;
import java.util.List;

/**
 * <h2>汉诺塔问题</h2>
 */
public class R08_Hanoi {
    public static void main(String[] args) {
        hanoi(3, 1, 2, 3);

        System.out.println("=======");
        ArrayDeque<Integer> a = new ArrayDeque<>(List.of(1, 2, 3)),
                b = new ArrayDeque<>(),
                c = new ArrayDeque<>();
        hanoi1(a, b, c);
    }

    /**
     * 分析汉诺塔问题的一般步骤, 可以归纳出: <br>
     *      要将n个盘子从a柱移动到c柱: <br>
     *      1. 先想办法将前n-1个盘子移动到b柱 <br>
     *      2. 📌将第n个盘子直接移到c柱 <br>
     *      3. 再想办法将b柱上的n-1个盘子移到c柱 <br>
     * <b>递推关系:</b>
     * <pre><code>
     * 设h(n, x, y, z)为将n个圆盘从x柱借助y柱移动到z柱
     *  则进行递归:
     *    当n > 0时:
     *      h(n - 1, a, c, b);
     *      直接将a柱上的唯一一个圆盘移动到c柱. 因为上一步已经将其余的所有圆盘移动到b柱了
     *      h(n - 1, b, a, c);
     *    当n <= 0时: (递归出口)
     *      无操作;
     * </code></pre>
     * 时间复杂度: <code>T(n) = 2T(n - 1) + c = O(2^n) (等比数列求和)</code>, 达到指数级, 很慢
     */
    public static void hanoi(int n, int a, int b, int c) {
        if (n > 0) {
            hanoi(n - 1, a, c, b);
            System.out.println(a + " -> " + c);
            hanoi(n - 1, b, a, c);
        }
    }

    /**
     * 将a柱中的n个圆盘借助b柱移动到c柱. <br>
     * 使用栈实现. {@link ArrayDeque} 为双向队列, 这里当做栈使用, 仅在队列头部操作
     */
    public static void hanoi(int n, ArrayDeque<Integer> a, ArrayDeque<Integer> b, ArrayDeque<Integer> c) {
        if (n > 0) {
            hanoi(n - 1, a, c, b);
            // 与JavaScript不同, 这里的push和pop都是在队列头部进行的
            c.push(a.pop());
            // System.out.printf(" %s,%s,%s |", a, b, c);
            hanoi(n - 1, b, a, c);
        }
    }

    /**
     * {@link #hanoi(int, ArrayDeque, ArrayDeque, ArrayDeque)} 每次调用时a, b, c的引用会变化, 不知道谁是谁 <br>
     * 这里构造一个内部类来区分a, b, c <br>
     * 将a上的圆盘通过b移动到c
     */
    public static void hanoi1(ArrayDeque<Integer> a, ArrayDeque<Integer> b, ArrayDeque<Integer> c) {
        new Object() {
            ArrayDeque<Integer> a;
            ArrayDeque<Integer> b;
            ArrayDeque<Integer> c;
            public void hanoi(ArrayDeque<Integer> a, ArrayDeque<Integer> b, ArrayDeque<Integer> c) {
                this.a = a;
                this.b = b;
                this.c = c;
                doHanoi(a.size(), a, b, c);
            }
            private void doHanoi(int n, ArrayDeque<Integer> a, ArrayDeque<Integer> b, ArrayDeque<Integer> c) {
                if (n > 0) {
                    doHanoi(n - 1, a, c, b);
                    // 与JavaScript不同, 这里的push和pop都是在队列头部进行的
                    c.push(a.pop());
                    System.out.printf(" %s,%s,%s |", this.a, this.b, this.c);
                    doHanoi(n - 1, b, a, c);
                }
            }
        }.hanoi(a, b, c);
    }
}
