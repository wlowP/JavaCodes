package wlow03_datastruct_algorithm.datastruct.w1_1_LinkedList;

import java.util.StringJoiner;

/**
 * <h2>简单单向链表节点类</h2>
 * 用于题目练习. 仅包含构造方法, 静态工具构造方法, 打印方法
 */
public class ListNode {
    /* 数据结构部分 */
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

    /* 工具方法, 可忽略 */
    // 打印链表
    public static void print(ListNode cur) {
        StringJoiner sj = new StringJoiner(", ", "[", "]");
        while (cur != null) {
            sj.add(String.valueOf(cur.value));
            cur = cur.next;
        }
        System.out.println(sj);
    }

    // 直接打印时, 输出以当前节点为头节点的链表
    @Override
    public String toString() {
        StringJoiner sj = new StringJoiner(", ", "[", "]");
        ListNode cur = this;
        while (cur != null) {
            sj.add(String.valueOf(cur.value));
            cur = cur.next;
        }
        return sj.toString();
    }

    // 根据传入的可变参数构造链表, 返回头节点
    public static ListNode ofList(int... nums) {
        ListNode head = null;
        for (int i = nums.length - 1; i >= 0; i--) {
            head = new ListNode(nums[i], head);
        }
        return head;
    }
}
