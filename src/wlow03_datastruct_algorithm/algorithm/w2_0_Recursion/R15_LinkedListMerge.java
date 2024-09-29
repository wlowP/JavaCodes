package wlow03_datastruct_algorithm.algorithm.w2_0_Recursion;

import wlow03_datastruct_algorithm.datastruct.w1_1_LinkedList.ListNode;

/**
 * <h2>合并两个有序单向链表, 返回合并后的链表</h2>
 * 新链表的节点应当由原链表拼接而成 <br>
 * https://leetcode.cn/problems/merge-two-sorted-lists
 */
public class R15_LinkedListMerge {
    public static void main(String[] args) {
        ListNode list1 = ListNode.ofList(1, 2, 4);
        ListNode list2 = ListNode.ofList(3, 4, 5, 6, 7, 10);

        ListNode merged = merge(list1, list2);

        ListNode.print(merged);
    }

    /**
     * <h3>方法1 - 循环</h3>
     * 两个指针分别指向两个链表头, 然后遍历并比较大小
     */
    public static ListNode merge(ListNode list1, ListNode list2) {
        if (list1 == null || list2 == null) {
            return list1 == null ? list2 : list1;
        }
        // 结果链表加一个头哨兵节点省去对头部的额外判断
        ListNode res = new ListNode(0, null);
        // cur用于在res尾部添加节点
        ListNode cur = res;
        // a, b指向当前比较的两项
        ListNode a = list1;
        ListNode b = list2;
        while (a != null && b != null) {
            if (a.value < b.value) {
                cur.next = a;
                a = a.next;
            } else if (b.value < a.value) {
                cur.next = b;
                b = b.next;
            } else {
                cur.next = a;
                a = a.next;
                cur = cur.next;
                cur.next = b;
                b = b.next;
            }
            cur = cur.next;
        }
        if (a == null) {
            cur.next = b;
        } else {
            cur.next = a;
        }
        return res.next;
    }
}
