package wlow03_datastruct_algorithm.datastruct.w1_1_LinkedList.exercise;

import wlow03_datastruct_algorithm.datastruct.w1_1_LinkedList.ListNode;

/**
 * <h2>查找链表的中间节点. 如果中间节点有两个则返回第二个</h2>
 * https://leetcode.cn/problems/middle-of-the-linked-list
 */
public class L08_LinkedListMiddleNode {
    public static void main(String[] args) {
        ListNode list = ListNode.ofList(3, 2, 1, 5, 4);
        ListNode mid = getMiddleNode1(list);
        System.out.println(mid == null ? null : mid.value);
    }

    /**
     * <h3>方法1 - 递归</h3>
     * 计算正序索引asc和逆序索引desc, 当asc = desc或者asc = desc + 1时返回对应节点 <br>
     * 正序索引, 逆序索引都从0开始 <br>
     * 正序索引在方法参数中, 逆序索引为方法返回值 <br>
     * 通过修改参数res的next属性来返回结果
     */
    public static ListNode getMiddleNode(ListNode list) {
        ListNode res = new ListNode(0, null);
        doGetMiddleNode(list, 0, res);
        return res.next;
    }
    public static int doGetMiddleNode(ListNode cur, int indexAsc, ListNode res) {
        if (cur == null) {
            return 0;
        }
        int indexDesc = doGetMiddleNode(cur.next, indexAsc + 1, res);
        // System.out.printf("value: %d asc: %d desc: %d\n", cur.value, indexAsc, indexDesc);
        if (indexAsc == indexDesc || indexAsc == indexDesc + 1) {
            res.next = cur;
        }
        return indexDesc + 1;
    }

    /**
     * <h3>📌📌方法2 - 快慢指针/双指针</h3>
     * 两个指针往后遍历, <b>慢指针一次走一步, 快指针一次走两步</b> <br>
     * 当快指针指向null或者尾节点时, 慢指针即为所求
     */
    public static ListNode getMiddleNode1(ListNode list) {
        ListNode a = list; // 慢指针
        ListNode b = list; // 快指针
        while (b != null && b.next != null) {
            a = a.next;
            b = b.next.next;
        }
        return a;
    }
}
