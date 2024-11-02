package wlow03_datastruct_algorithm.datastruct.w1_2_Queue;

import java.util.Iterator;
import java.util.StringJoiner;

/**
 * <h2>队列的数组实现</h2>
 * 底层是通过指针实现的环形数组
 */
public class ArrayQueue<E> implements MyQueue<E>, Iterable<E> {
    /**
     * 指针代表队列的头尾
     */
    private int head = 0;
    // tail 指向的位置为队列尾元素后一个位置, 不存储元素
    private int tail = 0;

    /**
     * 数组要多预留一个空位置, 以区分队列为空以及已满的状态
     */
    private final E[] data;
    /**
     * {@link #isEmpty()} 和 {@link #isFull()} 也可以用size来判断(size == 0, size == data.length) <br>
     * 此时 {@link #data} 初始化时就不用额外预留一个位置了 <br>
     * 并且 {@link #iterator()} 迭代器也不是记录索引而是记录遍历的个数count
     */
    private int size = 0;

    @SuppressWarnings("unchecked")
    public ArrayQueue(int capacity) {
        // 数组要多预留一个空位置, 以区分队列为空以及已满的状态
        // 队列已满时, data恰有一个空位
        data = (E[]) new Object[capacity + 1];
    }

    @SuppressWarnings("unchecked")
    public ArrayQueue() {
        // 默认容量为10
        data = (E[]) new Object[10 + 1];
    }

    @Override
    public boolean offer(E value) {
        if (isFull()) {
            return false;
        }
        data[tail] = value;
        tail = (tail + 1) % data.length;
        size++;
        return true;
    }

    @Override
    public E poll() {
        if (isEmpty()) {
            return null;
        }
        E value = data[head];
        data[head] = null; // 防止内存泄漏
        head = (head + 1) % data.length;
        size--;
        return value;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public E peek() {
        if (isEmpty()) {
            return null;
        }
        return data[head];
    }

    @Override
    public boolean isEmpty() {
        return head == tail;
    }

    @Override
    public boolean isFull() {
        // 因为data多预留了一个空位置, 所以isFull才能跟isEmpty区分
        return (tail + 1) % data.length == head;
    }

    @Override
    public Iterator<E> iterator() {
        return new Iterator<E>() {
            int cur = head;

            @Override
            public boolean hasNext() {
                return cur != tail;
            }

            @Override
            public E next() {
                E value = data[cur];
                cur = (cur + 1) % data.length;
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
}
