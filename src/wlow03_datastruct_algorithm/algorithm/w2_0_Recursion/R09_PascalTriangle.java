package wlow03_datastruct_algorithm.algorithm.w2_0_Recursion;

import java.util.Arrays;

/**
 * 杨辉三角(帕斯卡三角)
 */
public class R09_PascalTriangle {
    public static void main(String[] args) {

        int height = 5;
        init(height);

        // 用二维数组triangle进行备忘
        for (int i = 0; i < height; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.printf("%-5d", element(i, j));
            }
            System.out.println();
        }

        System.out.println("=======");

        // 仅用一行数组计算, 动态规划
        dp(height);
    }

    /**
     * <h3>1. 二维数组备忘机制</h3>
     * 初始化高度为i的杨辉三角, 二维数组, 以及交替计算的两个数组
     */
    static int[][] triangle;
    public static void init(int i) {
        // 先创建存放(部分)杨辉三角的二维表
        triangle = new int[i][];
        for (int j = 0; j < i; j++) {
            triangle[j] = new int[j + 1];
        }
        // 初始化后未填的项为0
        for (int i1 = 0; i1 < i; i1++) {
            triangle[i1][0] = 1;
            triangle[i1][i1] = 1;
        }

        // 初始化复用的一行数组
        row = new int[i];
        row[0] = 1;
    }

    /**
     * 获取杨辉三角第i行第j列的元素(i, j从0开始, i >= j) <br>
     * 带有备忘录(triangle), 自顶向下地填表, 避免重复计算
     */
    private static int element(int i, int j) {
        if (triangle[i][j] != 0) {
            return triangle[i][j];
        } else {
            int res = element(i - 1, j - 1) + element(i - 1, j);
            triangle[i][j] = res;
            return res;
        }
    }

    /**
     * <h3>2. 在一个数组内计算每一行 (动态规划)</h3>
     */
    static int[] row;
    public static void dp(int height) {
        for (int i = 0; i < height; i++) {
            // 📌每次从后往前计算, 就能一直复用一个数组
            for (int j = i; j > 0; j--) {
                row[j] = row[j] + row[j - 1];
            }
            System.out.println(Arrays.toString(row));
        }
    }

    /**
     * 没有备忘机制的版本
     */
    private static int element0(int i, int j) {
        if (i == 0 || i == j) {
            return 1;
        } else {
            return element0(i - 1, j - 1) + element0(i - 1, j);
        }
    }
}
