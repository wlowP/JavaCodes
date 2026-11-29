package wlow03_datastruct_algorithm.datastruct.w1_2_Queue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * <h1>队列</h1>
 * 一组顺序的数据集合, 只能在头部增加数据, 在尾部移除数据
 */
public class TestQueue {
    @Test
    @DisplayName("1. 队列的链表实现(单向环形链表)")
    void linkedListQueue() {
        LinkedListQueue<Integer> queue = new LinkedListQueue<>(3);
        queue.offer(1);
        queue.offer(2);
        queue.offer(3);
        System.out.println(queue.offer(4));
        System.out.println(queue);
        System.out.println(queue.isFull());
        queue.poll();
        queue.poll();
        System.out.println(queue);
        queue.poll();
        System.out.println(queue.isEmpty());
    }

    @Test
    @DisplayName("2. 队列的数组实现(环形数组)")
    void arrayQueue() {
        ArrayQueue<Integer> q = new ArrayQueue<>();
        q.offer(1);
        q.offer(2);
        q.offer(3);
        System.out.println(q);
    }

    @Test
    @DisplayName("3. 队列的数组实现, 指针采用位运算提供性能")
    void arrayQueue1() {
        ArrayQueueBitwise<String> q = new ArrayQueueBitwise<>(1 << 8);
        q.offer("a");
        q.offer("b");
        q.offer("c");
        System.out.println(q);
    }
}
