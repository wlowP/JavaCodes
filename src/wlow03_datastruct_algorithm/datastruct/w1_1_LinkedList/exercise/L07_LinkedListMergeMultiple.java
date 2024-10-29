package wlow03_datastruct_algorithm.datastruct.w1_1_LinkedList.exercise;

import wlow03_datastruct_algorithm.datastruct.w1_1_LinkedList.ListNode;

/**
 * <h2>合并多个有序链表, 返回合并后的链表</h2>
 * 新链表的节点应当由原链表拼接而成 <br>
 * https://leetcode.cn/problems/merge-k-sorted-lists
 */
public class L07_LinkedListMergeMultiple {
    public static void main(String[] args) {
        // lists = [[1,4,5],[1,3,4],[2,6]]
        ListNode[] lists = {
                ListNode.ofList(1, 4, 5),
                ListNode.ofList(1, 3, 4),
                ListNode.ofList(),
                ListNode.ofList(2, 6)
        };

        ListNode merged = mergeMultipleLists(lists);
        ListNode.print(merged);
    }

    /**
     * <h3>方法1 - 递归</h3>
     * 类似<b>归并排序</b>的归并部分 - <b>'分而治之'</b> - 分, 治, 合 <br>
     * mergeMultipleLists(lists, i, j): 将lists里面索引从i到j的链表全部合并. <br>
     * 递归时ij的范围减半, 然后复用合并两个链表的方法将(i, mid - 1), (mid, j)的部分再合并起来. <br>
     * i = j, 或者 i = j - 1 的情况就是递归出口
     */
    public static ListNode mergeMultipleLists(ListNode[] lists) {
        if (lists.length == 0) {
            return null;
        }
        return doMergeMultipleLists(lists, 0, lists.length - 1);
    }
    public static ListNode doMergeMultipleLists(ListNode[] lists, int i, int j) {
        // i和j指向同一个链表, 直接返回
        if (i == j) {
            return lists[i];
        }
        // i和j相邻时就是合并两个链表的情况
        // 但这种情况也可以不用if判断, 直接下一轮递归返回两个链表的合并结果
        // if (i == j - 1) {
        //     return R15_LinkedListMerge.merge(lists[i], lists[j]);
        // }
        int mid = (i + j) >>> 1;
        // i和j之间还有链表时, 从中间分开, 然后'归并'
        return L06_LinkedListMerge.merge(
                doMergeMultipleLists(lists, i, mid),
                doMergeMultipleLists(lists, mid + 1, j)
        );
    }
}
