package wlow03_datastruct_algorithm.datastruct.w1_0_DynamicArray.exercise;

import java.util.Arrays;

/**
 * <h2>合并两个有序数组</h2>
 * https://leetcode.cn/problems/merge-sorted-array
 */
public class D01_Merge2Arr {
    public static void main(String[] args) {
        // nums1长度能容纳nums2时
        /*int[] nums1 = {1, 2, 3, 0, 0, 0};
        int[] nums2 = {2, 5, 6};
        merge(nums1, 3, nums2, 3);
        System.out.println(Arrays.toString(nums1));*/

        int[] nums = {1, 5, 6, 2, 4, 10, 11};

        int[] res = new int[nums.length];
        merge1(nums, 0, 2, nums.length - 1, res);
        System.out.println(Arrays.toString(res));
    }

    /**
     * <h3>nums1长度能容纳nums2时: 方法1 - 循环</h3>
     * 在nums1从后往前遍历, 插入两个数组中较大的数 <br>
     * m, n分别为两个数组的元素个数(不是长度) <br>
     * 要求: 将nums2合并到nums1中. nums1的长度足够(长度大于元素数目)
     */
    public static void merge(int[] nums1, int m, int[] nums2, int n) {
        if (n == 0) {
            return;
        }
        if (m == 0) {
            // 如果传进来的初始数组就有一个为空, 直接拼接
            System.arraycopy(nums2, 0, nums1, 0, n);
            return;
        }
        m--;
        n--;
        // nums1从后往前遍历
        for (int cur = nums1.length - 1; cur >= 0; cur--) {
            if (nums1[m] >= nums2[n]) {
                nums1[cur] = nums1[m];
                m--;
                // 其中一个数组遍历完时, 把另一个数组的剩余部分直接拼接
                if (m == -1) {
                    System.arraycopy(nums2, 0, nums1, 0, n + 1);
                    break;
                }
            } else {
                nums1[cur] = nums2[n];
                n--;
                if (n == -1) {
                    break;
                }
            }
        }
    }

    /**
     * <h3>nums1和nums2为同一个数组中的连续两个区间时: 方法1 - 循环</h3>
     * nums1 = nums[i: mid]; nums2 = nums[mid + 1: j] <br>
     * res为结果数组, k为res的当前索引 <br>
     * ==> <b>需要额外耗费一个数组res的空间</b>
     */
    public static void merge1(int[] nums, int i, int mid, int j, int[] res) {
        // i, r分别为nums1, nums2的指针
        int r = mid + 1,
            k = 0;

        while (i <= mid && r <= j) {
            if (nums[i] <= nums[r]) {
                res[k] = nums[i];
                i++;
            } else {
                res[k] = nums[r];
                r++;
            }
            k++;
        }
        if (i > mid) {
            System.arraycopy(nums, r, res, k, j - r + 1);
        }
        if (r > j) {
            System.arraycopy(nums, i, res, k, mid - i + 1);
        }
    }
}
