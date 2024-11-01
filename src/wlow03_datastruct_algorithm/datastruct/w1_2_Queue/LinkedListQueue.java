package wlow03_datastruct_algorithm.datastruct.w1_2_Queue;

import java.util.Iterator;
import java.util.StringJoiner;

/**
 * <h2>队列的链表实现</h2>
 * 底层是单向环形链表: {@link wlow03_datastruct_algorithm.datastruct.w1_1_LinkedList.SinglyLinkedListSentinel}
 */
public class LinkedListQueue<E> implements MyQueue<E>, Iterable<E> {
    private final Node<E> head;
    private Node<E> tail;

    /**
     * 队列的元素个数(不包含哨兵节点)
     */
    private int size = 0;
    /**
     * 队列的最大长度(不包含哨兵节点) <br>
     * 默认为int最大值
     */
    private int capacity = Integer.MAX_VALUE;

    public LinkedListQueue() {
        head = new Node<>(null, null);
        tail = head;
        tail.next = head;
    }

    public LinkedListQueue(int capacity) {
        this();
        this.capacity = capacity;
    }

    @Override
    public boolean offer(E value) {
        if (isFull()) {
            return false;
        }
        tail = (tail.next = new Node<>(value, head));
        size++;
        return true;
    }

    @Override
    public E poll() {
        if (isEmpty()) {
            return null;
        }
        Node<E> first = head.next;
        head.next = first.next;
        // 只有一个节点时需要额外修改尾节点指针
        if (first == tail) {
            tail = head;
        }
        size--;
        return first.value;
    }

    @Override
    public E peek() {
        return head.next.value;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return head == tail;
    }

    @Override
    public boolean isFull() {
        return size == capacity;
    }

    @Override
    public Iterator<E> iterator() {
        return new Iterator<E>() {
            Node<E> cur = head.next;

            @Override
            public boolean hasNext() {
                return cur != head;
            }

            @Override
            public E next() {
                E value = cur.value;
                cur = cur.next;
                return value;
            }
        };
    }

    @Override
    public String toString() {
        StringJoiner sj = new StringJoiner(", ", "[", "]");
        for (E e : this) {
            sj.add(e.toString());
        }
        return sj.toString();
    }

    private static class Node<E> {
        E value;
        Node<E> next;

        public Node(E value, Node<E> next) {
            this.value = value;
            this.next = next;
        }
    }
}
