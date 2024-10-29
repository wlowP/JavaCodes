package wlow03_datastruct_algorithm.datastruct.w1_1_LinkedList.exercise;

import wlow03_datastruct_algorithm.datastruct.w1_1_LinkedList.ListNode;

/**
 * <h2>单向链表根据传入的值删除所有对应值的节点, 并返回新链表的头结点</h2>
 * https://leetcode.cn/problems/remove-linked-list-elements
 */
public class L02_LinkedListDelByValue {
    public static void main(String[] args) {
        ListNode head = ListNode.ofList(1, 2, 2, 3, 3, 4);

        ListNode.print(head);
        ListNode newHead = deleteByValue2(head, 4);

        ListNode.print(newHead);

    }

    /**
     * <h3>方法1 - 循环</h3>
     * 加一个指针记录一下当前节点的上一个节点prev
     */
    public static ListNode deleteByValue(ListNode head, int value) {
        ListNode cur = head;
        // 记录一下上一个节点以便删除
        ListNode prev = null;
        while (cur != null) {
            if (cur.value == value) {
                if (prev == null) {
                    // 删除头结点
                    head = head.next;
                    cur = head;
                } else {
                    // 删除中间和尾部节点
                    cur = cur.next;
                    prev.next = prev.next.next;
                }
            } else {
                prev = cur;
                cur = cur.next;
            }
        }
        return head;
    }

    /**
     * 方法1可以在链表头部前插入一个哨兵节点, 这样删除头节点时就不用特殊处理了
     */
    public static ListNode deleteByValueSentinel(ListNode head, int value) {
        // 头部插入一个哨兵节点
        head = new ListNode(0, head);
        ListNode cur = head.next;
        // 记录一下上一个节点以便删除
        ListNode prev = head;
        while (cur != null) {
            if (cur.value == value) {
                // 因为有哨兵节点, 不用额外考虑删除头节点的情况了
                prev.next = cur.next;
                // 删除节点时prev保持不变
            } else {
                prev = cur;
            }
            cur = cur.next;
        }
        return head.next;
    }

    /**
     * <h3>方法2 - 逆序递归删除</h3>
     * 先在链表头插入一个哨兵节点, 然后逆序递归遍历链表并删除目标节点
     */
    public static ListNode deleteByValue1(ListNode head, int value) {
        // 头部插入一个哨兵节点, 以免递归时额外判断头节点
        head = new ListNode(0, head);
        doDeleteByValue1(head, value);
        return head.next;
    }
    /**
     * doDeleteByValue1(cur, value): 将节点cur之后(不包含cur)的所有值等于value的节点删除
     */
    private static void doDeleteByValue1(ListNode cur, int value) {
        // 初次递归时cur为哨兵节点, 不会是null
        if (cur.next == null) {
            return;
        }
        doDeleteByValue1(cur.next, value);
        if (cur.next.value == value) {
            cur.next = cur.next.next;
        }
    }

    /**
     * <h3>方法3 - 正序递归删除</h3>
     * 📌📌deleteByValue2(cur, value): 返回以cur为首的链表, 其中值为value的节点都已被删除.
     */
    public static ListNode deleteByValue2(ListNode cur, int value) {
        if (cur != null) {
            if (cur.value == value) {
                // 删除时, 也就是跳过当前节点, 直接返回下一个节点的递归结果
                return deleteByValue2(cur.next, value);
            } else {
                // 不删除时, 直接返回cur, 但是要修改cur.next, 因为其下一个节点可能是被删除的节点
                cur.next = deleteByValue2(cur.next, value);
            }
        }
        // 也涵盖了cur为尾部节点之后的null的情况
        return cur;
    }
}
