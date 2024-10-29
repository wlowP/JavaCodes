package wlow03_datastruct_algorithm.datastruct.w1_1_LinkedList.exercise;

import wlow03_datastruct_algorithm.datastruct.w1_1_LinkedList.ListNode;

/**
 * <h2>单向链表删除倒数第n个节点, 返回新链表的头结点</h2>
 * https://leetcode.cn/problems/remove-nth-node-from-end-of-list
 */
public class L03_LinkedListDelFromEnd {
    public static void main(String[] args) {
        ListNode head = ListNode.ofList(1, 2, 3, 4, 5);
        ListNode.print(head);

        ListNode newHead = deleteFromEnd1(head, 5123);
        ListNode.print(newHead);
    }

    /**
     * <h3>方法1 - 逆序递归遍历删除</h3>
     * 思路: 先逆序递归获得逆序的索引, 然后再判断是否要删除. <br>
     * 想要获得逆序索引, 可以在递归时返回索引值
     */
    public static ListNode deleteFromEnd(ListNode head, int n) {
        // 头部加哨兵节点, 递归时就可不用额外判断头节点
        head = new ListNode(0, head);
        doDeleteFromEnd(head, n);
        return head.next;
    }
    /**
     * @return 📌📌当前遍历到的链表项对应的逆序索引值
     */
    private static int doDeleteFromEnd(ListNode cur, int n) {
        if (cur.next == null) {
            // 逆序遍历到倒数第一项时, 索引开始计数, 返回1
            return 1;
        }
        // 下一个节点的逆序索引值
        int index = doDeleteFromEnd(cur.next, n);
        // 从前往后删除, 所以需要链表头部有哨兵节点
        if (index == n) {
            cur.next = cur.next.next;
        }
        return index + 1;
    }

    /**
     * <h3>方法2 - 快慢指针</h3>
     * 准备两个指针指向head, 其中一个向后移动n位, 然后两个同时向后移动直到'快'的指针到尾部 <br>
     * 此时删除'慢'指针对应的项即可
     */
    public static ListNode deleteFromEnd1(ListNode head, int n) {
        // 头部加哨兵节点, 循环时不用额外判断链表头部情况
        head = new ListNode(0, head);
        // p1, p2分别为慢指针, 快指针
        ListNode p1 = head;
        ListNode p2 = head;
        if (head.next == null) {
            return null;
        }
        // 快指针先向后移动n位
        int offset = 0;
        while (offset < n && p2.next != null) {
            p2 = p2.next;
            offset++;
        }
        // n过大的情况, 无需删除:
        if (offset < n) {
            return head.next;
        }
        while (p2.next != null) {
            p1 = p1.next;
            p2 = p2.next;
        }
        p1.next = p1.next.next;
        return head.next;
    }
}
