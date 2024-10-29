package wlow03_datastruct_algorithm.datastruct.w1_1_LinkedList.exercise;

import wlow03_datastruct_algorithm.datastruct.w1_1_LinkedList.ListNode;

/**
 * <h2>有序单向链表删除值重复的节点, 使得每个值只出现一次, 返回去重后的链表头部</h2>
 * https://leetcode.cn/problems/remove-duplicates-from-sorted-list
 */
public class L04_LinkedListDistinct {
    public static void main(String[] args) {
        // 传入的链表已升序排序
        ListNode head = ListNode.ofList(1, 2, 2, 3, 4, 4, 4);
        ListNode newHead = distinct1(head);
        ListNode.print(newHead);
    }

    /**
     * <h3>方法1 - 循环</h3>
     * 遍历, 比较current项与下一项的值并决定是否删除即可
     */
    public static ListNode distinct(ListNode head) {
        ListNode cur = head;
        // 可以额外判断头节点为空的情况, 也可以插入哨兵节点
        if (cur == null) {
            return null;
        }
        while (cur.next != null) {
            if (cur.value == cur.next.value) {
                cur.next = cur.next.next;
                continue;
            }
            cur = cur.next;
        }
        return head;
    }

    /**
     * <h3>方法2 - 正序递归去重</h3>
     * 📌📌参考 {@link L02_LinkedListDelByValue#deleteByValue2}
     */
    public static ListNode distinct1(ListNode cur) {
        if (cur != null && cur.next != null) {
            if (cur.value == cur.next.value) {
                return distinct1(cur.next);
            } else {
                cur.next = distinct1(cur.next);
            }
        }
        return cur;
    }
}
