package wlow03_datastruct_algorithm.datastruct.w1_1_LinkedList.exercise;

import wlow03_datastruct_algorithm.datastruct.w1_1_LinkedList.ListNode;

import java.util.HashSet;
import java.util.Set;

/**
 * <h2>判断单向链表中是否包含环</h2>
 * https://leetcode.cn/problems/linked-list-cycle
 */
public class L10_LinkedListCycle {
    public static void main(String[] args) {
        ListNode cycle = new ListNode(2, null);
        ListNode listWithCycle = new ListNode(1, cycle);
        // tail
        cycle.next = new ListNode(6, cycle);
        for (int i = 5; i > 2; i--) {
            cycle.next = new ListNode(i, cycle.next);
        }
        // listWithCycle = [1, 2, 3, 4, 5, 6], 并且6又指向2, 包含环

        ListNode list = ListNode.ofList(1, 2, 3, 4, 5, 6);

        System.out.println(hasCycle(list));
        System.out.println(hasCycle(listWithCycle));
    }

    /**
     * <h3>方法1 - 📌📌快慢指针法</h3>
     * 原理: 如果链表存在环, 用一快一慢两个指针去遍历, 则一定会在某个时刻相遇 <br>
     * 实则为弗洛伊德环检测算法(龟兔赛跑算法)的第一部分 <br>
     * 时空复杂度分别为O(n), O(1)
     */
    public static boolean hasCycle(ListNode list) {
        // 确保处理的链表长度大于1
        if (list == null || list.next == null) {
            return false;
        }

        ListNode a = list; // 慢指针(龟)
        ListNode b = list; // 快指针(兔)

        while (b != null && b.next != null) {
            a = a.next;
            b = b.next.next;
            if (a == b) {
                return true;
            }
        }

        return false;
    }

    /**
     * <h3>方法2 - 利用Set判断重复</h3>
     * 时空复杂度都是O(n)
     */
    public static boolean hasCycle1(ListNode list) {
        Set<ListNode> nodes = new HashSet<>();
        while (list != null) {
            if (!nodes.add(list)) {
                return true;
            }
            list = list.next;
        }
        return false;
    }
}
