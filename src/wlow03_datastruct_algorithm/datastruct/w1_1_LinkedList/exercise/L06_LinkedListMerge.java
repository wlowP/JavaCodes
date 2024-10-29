package wlow03_datastruct_algorithm.datastruct.w1_1_LinkedList.exercise;

import wlow03_datastruct_algorithm.datastruct.w1_1_LinkedList.ListNode;

/**
 * <h2>合并两个有序单向链表, 返回合并后的链表</h2>
 * 新链表的节点应当由原链表拼接而成 <br>
 * https://leetcode.cn/problems/merge-two-sorted-lists
 */
public class L06_LinkedListMerge {
    public static void main(String[] args) {
        ListNode list1 = ListNode.ofList(1, 2, 4);
        ListNode list2 = ListNode.ofList(3, 4, 5, 6, 7, 10);

        ListNode merged = merge2(list1, list2);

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
        // a, b指向当前比较的两项. 其实可以直接用list1, list2代替a和b
        ListNode a = list1;
        ListNode b = list2;
        while (a != null && b != null) {
            if (a.value < b.value) {
                cur.next = a;
                a = a.next;
            } else {
                // 相等的情况当做a > b或a < b都行
                cur.next = b;
                b = b.next;
            }
            cur = cur.next;
        }
        // 其中一个链表处理完了, 直接将另一个链表的剩余部分(或者null)整个拼接即可
        if (a == null) {
            cur.next = b;
        } else {
            cur.next = a;
        }
        return res.next;
    }

    /**
     * <h3>方法1.5 - 尾递归</h3>
     * 将方法1直接改为递归的形式, 属于<b>尾递归</b>, 本质上跟方法1没区别
     */
    public static ListNode merge1(ListNode head1, ListNode head2) {
        ListNode res = new ListNode(0, null);
        doMerge1(head1, head2, res);
        return res.next;
    }
    private static void doMerge1(ListNode a, ListNode b, ListNode cur) {
        if (a == null) {
            cur.next = b;
            return;
        }
        if (b == null) {
            cur.next = a;
            return;
        }
        if (a.value < b.value) {
            cur.next = a;
            doMerge1(a.next, b, cur.next);
        } else {
            cur.next = b;
            doMerge1(a, b.next, cur.next);
        }
    }

    /**
     * <h3>方法2 - 递归</h3>
     * 📌📌递归时不需要cur指针了, 直接就地修改链表节点的next <br>
     * 然后返回较小的节点 <br>
     * '穿针引线'的感觉 <br>
     * <b>思路: </b><br>
     *   首先想到每次递归最后返回较小的节点 <br>
     *   然后观察到, 每层递归的返回值按照'递'的方向串联起来即为所求的合并链表 <br>
     *   于是, 每次递归返回较小节点前先把返回值串起来, 即先修改较小节点的next
     */
    public static ListNode merge2(ListNode a, ListNode b) {
        if (a == null) {
            return b;
        }
        if (b == null) {
            return a;
        }
        if (a.value < b.value) {
            a.next = merge2(a.next, b);
            return a;
        } else {
            b.next = merge2(a, b.next);
            return b;
        }
    }
}
