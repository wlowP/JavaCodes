package wlow03_datastruct_algorithm.datastruct.w1_1_LinkedList.exercise;

import wlow03_datastruct_algorithm.datastruct.w1_1_LinkedList.ListNode;

/**
 * <h2>有序单向链表删除值重复的节点, 重复的元素一个都不留. 返回去重后的链表</h2>
 */
public class L05_LinkedListDelDuplicate {
    public static void main(String[] args) {
        ListNode head = ListNode.ofList(1, 1, 2, 2, 2, 3, 4, 4, 5, 5, 6, 7, 7);

        ListNode newHead = delDuplicate1(head);

        ListNode.print(newHead);
    }

    /**
     * <h3>方法1 - 循环</h3>
     * 因为当前遍历到的节点本身也可能被删除, 所以加一个prev指针指向上一个节点
     */
    public static ListNode delDuplicate(ListNode head) {
        if (head == null) {
            return null;
        }
        // 加入头部哨兵节点, 免去循环中对头部节点的额外判断
        head = new ListNode(0, head);
        ListNode cur = head.next;
        ListNode prev = head;
        while (cur.next != null) {
            if (cur.value == cur.next.value) {
                // 发现值相等, 先循环删除当前节点后所有值相等的节点
                do {
                    // 这样是在不断移动指针直到不重复的节点
                    cur = cur.next;
                    // 也可以是 cur.next = cur.next.next 直接删除节点
                } while (cur.next != null && cur.value == cur.next.value);
                // 然后再借助prev指针将当前节点也删除
                prev.next = cur.next;
                // 📌📌但是尾部节点的情况需要额外判断, 因为最外层的while循环判断的是cur.next != null
                if (cur.next == null) {
                    break;
                }
            } else {
                prev = cur;
            }
            cur = cur.next;
        }
        return head.next;
    }

    /**
     * <h3>方法2 - 递归</h3>
     */
    public static ListNode delDuplicate1(ListNode cur) {
        if (cur != null && cur.next != null) {
            if (cur.value == cur.next.value) {
                // 📌📌p一直找到不重复的节点, 然后直接返回p的递归结果
                ListNode p = cur.next.next;
                while (p != null && p.value == cur.value) {
                    p = p.next;
                }
                return delDuplicate1(p);
            } else {
                cur.next = delDuplicate1(cur.next);
            }
        }
        return cur;
    }
}
