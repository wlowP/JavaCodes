package wlow03_datastruct_algorithm.datastruct.w1_2_Queue;

import java.util.Iterator;
import java.util.StringJoiner;

/**
 * <h2>数组队列 - 使用位运算提高性能</h2>
 *  - 原理为二进制除法运算, 当除数为2^n时, 被除数的后n位即为余数 <br>
 *  - 将被除数与2^n - 1按位与运算即可得余数(模运算) <br>
 * 于是要求底层数组data的长度须为2^n, 并且每次插入/删除元素时, head和tail都直接++ <br>
 * 因为按位与运算对符号位一视同仁, 所以无需考虑head和tail数值溢出的情况
 */
public class ArrayQueueBitwise<E> implements MyQueue<E>, Iterable<E> {
    /**
     * 指针代表队列的头尾
     */
    private int head = 0;
    // tail 指向的位置为队列尾元素后一个位置, 也即是要插入元素的位置
    private int tail = 0;

    /**
     * 📌📌数组的长度限制为2^n, 以便进行位运算 <br>
     * 此时不需要额外留一个位置, 因为head总是 <= tail
     */
    private final E[] data;

    @SuppressWarnings("unchecked")
    public ArrayQueueBitwise(int capacity) {
        // 需要检测capacity是否为2^n, 可以用位运算判断
        if ((capacity & (capacity - 1)) != 0) {
            // throw new IllegalArgumentException("容量必须为2的指数");
            // 除了直接抛异常, 也可以转换成大于capacity的最小的2的指数
            // java.lang.Math里面没有log2(x)函数, 因此得用换底公式
            capacity = 1 << (int) (Math.log10(capacity) / Math.log10(2)) + 1;
        }
        data = (E[]) new Object[capacity];
    }

    @SuppressWarnings("unchecked")
    public ArrayQueueBitwise() {
        // 默认容量为128
        data = (E[]) new Object[1 << 7];
    }

    @Override
    public boolean offer(E value) {
        if (isFull()) {
            return false;
        }
        // 📌📌按位与运算, 直接从tail(的二进制串)中'截取'出余数部分, 达到模运算的效果
        // 所以要求data的长度一定是2^n
        data[tail & (data.length - 1)] = value;
        // 直接+1
        tail++;
        return true;
    }

    @Override
    public E poll() {
        if (isEmpty()) {
            return null;
        }
        int index = head & (data.length - 1);
        E value = data[index];
        data[index] = null; // 防止内存泄漏
        head++;
        return value;
    }

    @Override
    public int size() {
        return tail - head;
    }

    @Override
    public E peek() {
        if (isEmpty()) {
            return null;
        }
        return data[head & (data.length - 1)];
    }

    @Override
    public boolean isEmpty() {
        return head == tail;
    }

    @Override
    public boolean isFull() {
        // 就算tail, head数值溢出也没问题
        return tail - head == data.length;
    }

    @Override
    public Iterator<E> iterator() {
        return new Iterator<>() {
            int cur = head;

            @Override
            public boolean hasNext() {
                return cur != tail;
            }

            @Override
            public E next() {
                E value = data[cur & (data.length - 1)];
                cur++;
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
