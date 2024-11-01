package wlow03_datastruct_algorithm.datastruct.w1_2_Queue;

public interface MyQueue<E> {
    /**
     * 向队列尾部插入值
     * @param value 要插入的值
     * @return 插入成功返回true, 否则返回false
     */
    boolean offer(E value);

    /**
     * 从队列头移除值并返回之
     * @return 队列头部的值. 队列长度为0时返回null
     */
    E poll();

    /**
     * 获取队列头部的值
     * @return 队列头部的值. 队列长度为0时返回null
     */
    E peek();

    /**
     * 获取队列中元素的个数
     * @return 队列中元素的个数
     */
    int size();

    /**
     * 检查队列是否为空
     * @return 队列为空时返回true, 否则返回false
     */
    boolean isEmpty();

    /**
     * 检查队列元素是否已满
     * @return 队列元素个数达到容量时返回true, 否则返回false
     */
    boolean isFull();
}
