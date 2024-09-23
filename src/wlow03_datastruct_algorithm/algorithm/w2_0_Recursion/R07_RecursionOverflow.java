package wlow03_datastruct_algorithm.algorithm.w2_0_Recursion;

import org.junit.jupiter.api.Test;

/**
 * <h2>尾递归及爆栈问题</h2>
 * <h3>尾调用</h3>
 * 尾调用是指函数最后一步仍是调用函数的情况. 比如
 * <pre><code>
 *     function a() {
 *         return b()
 *     }
 *     function c() {
 *         b()
 *     }
 * </code></pre>
 * 📌📌但是以下情况都不属于尾调用, 因为最后一步并非调用函数
 * <pre><code>
 *     function a() {
 * 	       let c = b()
 *         return c
 *     }
 *     function a() {
 *         let a = 1
 *         return b() + a // 最后一步实际上是加法操作
 *     }
 * </code></pre>
 * 而尾递归就是指函数最后一步调用自身的情况. <br>
 * 递归时, <b>外层递归在内层完成返回之前都会一直占用内存空间, 在递归深度较大时容易爆栈</b> <br>
 * 一些语言(比如C++, Scala)的编译器能对<b>尾递归</b>进行优化, 使其成为类似顺序调用的情况 <br>
 * <h3>📌📌想要从根本上解决递归爆栈问题, 最好将递归改为循环, 或者加入备忘机制</h3>
 * <b>尾递归很容易改为循环</b>
 */
public class R07_RecursionOverflow {
    @Test
    void sumRec() {
        // 递归爆栈
        System.out.println(sum(100000000));
    }

    @Test
    void sumLoop() {
        System.out.println(sumLoop(100000000));
    }

    /**
     * 非尾递归版本的求和方法. n太大时会爆栈
     */
    static int sum(int n) {
        if (n == 1) {
            return 1;
        }
        return n + sum(n - 1);
    }

    /**
     * 尾递归版本的求和方法. 但是Java编译器并不支持尾递归优化, 所以n太大时仍会爆栈
     */
    static int sumTailRec(int n, int accumulator) {
        if (n == 1) {
            return 1 + accumulator;
        }
        return sumTailRec(n - 1, n + accumulator);
    }

    /**
     * 循环版的求和方法, 解决了n过大时递归爆栈的问题
     */
    static int sumLoop(int n) {
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += i;
        }
        return sum;
    }
}
