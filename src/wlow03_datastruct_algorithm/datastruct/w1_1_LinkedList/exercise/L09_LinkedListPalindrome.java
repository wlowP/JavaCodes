package wlow03_datastruct_algorithm.datastruct.w1_1_LinkedList.exercise;

import wlow03_datastruct_algorithm.datastruct.w1_1_LinkedList.ListNode;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * <h2>判断单向链表是否为回文链表</h2>
 * https://leetcode.cn/problems/palindrome-linked-list
 */
public class L09_LinkedListPalindrome {
    public static void main(String[] args) {
        ListNode list = ListNode.ofList(1, 2, 3, 3, 2, 1);
        System.out.println(isPalindrome1(list));
    }

    /**
     * <h3>方法1 - 转数组</h3>
     * 时空复杂度都是O(n)
     */
    public static boolean isPalindrome(ListNode list) {
        if (list == null || list.next == null) {
            return true;
        }
        // 转数组
        List<Integer> arr = new ArrayList<>();
        while (list != null) {
            arr.add(list.value);
            list = list.next;
        }
        int l = 0, r = arr.size() - 1;
        while (Objects.equals(arr.get(l), arr.get(r)) && l < r) {
            l++;
            r--;
        }
        return l >= r;
    }

    /**
     * <h3>方法2 - 📌📌从中点'对折', 反转一半然后比较</h3>
     * 时空复杂度分别为O(n), O(1) <br>
     * 找中点: {@link L08_LinkedListMiddleNode} <br>
     * 反转链表: {@link L01_ReverseLinkedList}
     */
    public static boolean isPalindrome1(ListNode head) {
        if (head == null || head.next == null) {
            return true;
        }
        // 先找中点
        ListNode middle = L08_LinkedListMiddleNode.getMiddleNode1(head);

        // 然后反转一半, '对折'
        // 此方法会修改原链表list, 删除middle之后的节点
        // 则head.length或者等于halfReversed.length(链表长度为奇数), 或者比halfReversed.length大1
        ListNode halfReversed = L01_ReverseLinkedList.reverse1(middle);

        while (halfReversed != null) {
            if (head.value != halfReversed.value) {
                return false;
            }
            head = head.next;
            halfReversed = halfReversed.next;
        }

        return true;
    }

    /**
     * <h3>方法2优化📌📌</h3>
     * 时间常数优化, 复杂度不变. <br>
     * 找中点和反转的操作可以同时进行, 只不过此时反转的是前半个链表
     */
    public static boolean isPalindrome2(ListNode head) {
        // 先找中点, 同时反转前半部分链表
        ListNode middle = head;
        ListNode b = head;
        ListNode temp;
        ListNode halfReversed = null;
        while (b != null && b.next != null) {
            // 寻找中点和反转的操作整到一起
            // 结果: 将中间节点之前的链表反转
            temp = middle;
            middle = middle.next;
            b = b.next.next;
            temp.next = halfReversed;
            halfReversed = temp;
        }

        // 链表有奇数个节点时, 跳过中间节点, 因为不需要考虑
        // 也能确保middle和halfReversed的长度保持相等
        if (b != null) {
            middle = middle.next;
        }

        while (halfReversed != null) {
            if (halfReversed.value != middle.value) {
                return false;
            }
            halfReversed = halfReversed.next;
            middle = middle.next;
        }

        return true;
    }
}
