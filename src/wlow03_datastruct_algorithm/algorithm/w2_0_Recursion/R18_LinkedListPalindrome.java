package wlow03_datastruct_algorithm.algorithm.w2_0_Recursion;

import wlow03_datastruct_algorithm.datastruct.w1_1_LinkedList.ListNode;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * <h2>判断链表是否为回文链表</h2>
 * https://leetcode.cn/problems/palindrome-linked-list
 */
public class R18_LinkedListPalindrome {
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
     * <h3>方法2 - 从中点'对折', 反转一半然后比较</h3>
     * 时空复杂度分别为O(n), O(1) <br>
     * 找中点: {@link R17_LinkedListMiddleNode} <br>
     * 反转链表: {@link R10_ReverseLinkedList}
     */
    public static boolean isPalindrome1(ListNode head) {
        if (head == null || head.next == null) {
            return true;
        }
        // 先找中点
        ListNode middle = R17_LinkedListMiddleNode.getMiddleNode1(head);

        // 然后反转一半, '对折'
        // 此方法会修改原链表list, 删除middle之后的节点
        // 则list.length或者等于halfReversed.length(链表长度为奇数), 或者比halfReversed.length大1
        ListNode halfReversed = R10_ReverseLinkedList.reverse1(middle);

        while (halfReversed != null) {
            if (head.value != halfReversed.value) {
                return false;
            }
            head = head.next;
            halfReversed = halfReversed.next;
        }

        return true;
    }
}
