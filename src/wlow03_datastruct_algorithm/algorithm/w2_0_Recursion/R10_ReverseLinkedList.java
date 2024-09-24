package wlow03_datastruct_algorithm.algorithm.w2_0_Recursion;

import java.util.StringJoiner;

/**
 * <h2>反转单向链表</h2>
 * 力扣: https://leetcode.cn/problems/reverse-linked-list/
 */
public class R10_ReverseLinkedList {
    public static void main(String[] args) {
        // [1, 2, 3]
        ListNode head = new ListNode(1, null);
        head.next = new ListNode(3, head.next);
        head.next = new ListNode(2, head.next);

        ListNode newHead = new ListNode();
        reverse(head, newHead);

        print(head);
        // 1. 正序遍历并构造新链表
        print(newHead.next);

        // 2. 递归倒序遍历, 修改原链表并返回反转后的链表头
        ListNode reversed = reverse(head);
        print(reversed);

        // reset
        System.out.println("=====reset=====");
        head = new ListNode(1, null);
        head.next = new ListNode(3, head.next);
        head.next = new ListNode(2, head.next);

        print(reverse1(head));
    }

    /**
     * <h3>方法1 - 顺序遍历原来的链表并构造一个新链表.</h3>
     * 不断在新链表的头部按顺序插入节点即可 <br>
     * 可以直接循环遍历, 这里用递归遍历
     */
    public static void reverse(ListNode cur, ListNode newList) {
        if (cur == null) {
            return;
        }
        newList.next = new ListNode(cur.value, newList.next);
        reverse(cur.next, newList);
    }

    /**
     * <h3>方法2 - 递归倒序遍历, 修改节点的next属性</h3>
     * 递归倒序遍历, 令当前节点的下一个节点的next指向当前节点 <br>
     * 同时令当前节点的next为null <br>
     * 原链表的尾部节点为反转链表的头结点, 直接返回
     */
    public static ListNode reverse(ListNode cur) {
        // 判断cur==null以应对传入空链表的情况
        if (cur == null || cur.next == null) {
            // 说明这是反转后新链表的头部
            return cur;
        }
        ListNode newHead = reverse(cur.next);
        cur.next.next = cur;
        cur.next = null;
        return newHead;
    }

    /**
     * <h3>方法3 - 从旧链表移除节点, 同时添加到新链表头部</h3>
     * 是循环操作, 空间效率比递归要高 <br>
     *  其实就是准备了两个链表数据结构, 旧链表不断removeFirst并返回被删除节点 <br>
     *  新链表不断addFirst <br>
     * 上述为内容此方法的<b>面向对象版本</b>:
     * <pre><code>
     *     SinglyLinkedList oldList = new SinglyLinkedList(oldHead);
     *     SinglyLinkedList newList = new SinglyLinkedList();
     *
     *     while(oldList.size() > 0) {
     *         newList.addFirst(oldList.removeFirst());
     *     }
     *
     *     print(newList);
     * </code></pre>
     */
    public static ListNode reverse1(ListNode oldHead) {
        // oldHead, newHead对应两个链表的包装数据结构, temp记录旧链表被删除的节点
        ListNode temp;
        ListNode newHead = null;
        while (oldHead != null) {
            // 记录一下旧链表被删除的节点
            temp = oldHead;
            // 从旧链表头部移除节点(removeFirst), 同时也是推进循环
            oldHead = oldHead.next;
            // 然后将此节点添加到新链表头部(addFirst(temp))
            temp.next = newHead;
            newHead = temp;
        }
        return newHead;
    }

    public static class ListNode {
        public int value;
        public ListNode next;

        public ListNode() {}

        public ListNode(int value) {
            this.value = value;
        }

        public ListNode(int value, ListNode next) {
            this.value = value;
            this.next = next;
        }
    }

    public static void print(ListNode cur) {
        StringJoiner sj = new StringJoiner(", ", "[", "]");
        while (cur != null) {
            sj.add(String.valueOf(cur.value));
            cur = cur.next;
        }
        System.out.println(sj);
    }
}
