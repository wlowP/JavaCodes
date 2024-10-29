package wlow03_datastruct_algorithm.datastruct.w1_1_LinkedList.exercise;

import wlow03_datastruct_algorithm.datastruct.w1_1_LinkedList.ListNode;

import java.util.HashSet;
import java.util.Set;

/**
 * <h2>检测单向链表中的环并返回环的起始节点. 否则返回null</h2>
 * https://leetcode.cn/problems/linked-list-cycle-ii
 */
public class L11_LinkedListCycleII {
    public static void main(String[] args) {
        ListNode list = ListNode.ofList(1, 2, 3, 4, 5, 6);

        ListNode cycle = new ListNode(2, null);
        ListNode listWithCycle = new ListNode(1, cycle);
        // tail
        cycle.next = new ListNode(6, cycle);
        for (int i = 5; i > 2; i--) {
            cycle.next = new ListNode(i, cycle.next);
        }
        // listWithCycle = [1, 2, 3, 4, 5, 6], 并且6又指向2, 包含环

        System.out.println(getListCycleStart(list));
        System.out.println(getListCycleStart(listWithCycle).value);
    }

    /**
     * <h3>方法1 - 快慢指针法 (龟兔赛跑)</h3>
     * 实则为弗洛伊德环检测算法(龟兔赛跑算法)的整体. <br>
     * 先用 {@link L10_LinkedListCycle} 判断, 有环时让其中一个指针回到链表头, 另一个在原地不动 <br>
     * 然后两个指针都每次只走一步, 下次相遇时就是在环的入口 <br>
     * 时空复杂度分别为O(n), O(1)
     */
    public static ListNode getListCycleStart(ListNode head) {
        // 确保处理的链表长度大于1
        if (head == null || head.next == null) {
            return null;
        }

        ListNode a = head; // 慢指针(龟)
        ListNode b = head; // 快指针(兔)

        while (b != null && b.next != null) {
            a = a.next;
            b = b.next.next;
            if (a == b) {
                // 一个指针回到起点, 然后共速遍历, 直到下次相遇即为环的入口
                a = head;
                while (a != b) {
                    a = a.next;
                    b = b.next;
                }
                return a;
            }
        }

        return null;
    }

    /**
     * <h3>方法2 - 利用Set集合</h3>
     * 时空复杂度都是O(n)
     */
    public static ListNode getListCycleStart1(ListNode head) {
        Set<ListNode> nodes = new HashSet<>();
        while (head != null) {
            if (!nodes.add(head)) {
                return head;
            }
            head = head.next;
        }
        return null;
    }
}
