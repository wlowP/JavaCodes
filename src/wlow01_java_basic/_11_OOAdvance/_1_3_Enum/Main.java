package wlow01_java_basic._11_OOAdvance._1_3_Enum;

import java.util.Arrays;

/**
 * 枚举类
 */
public class Main {
    public static void main(String[] args) {
        // 枚举默认继承了java.lang.Enum抽象类, 不能再继承其他类
        // 抽象类中的唯一的常量属性是String name, 用于存储枚举值的名字
        // Direction里面4的个枚举值, 会被实例化为4个对象, 其name属性分别为Up, Down, Left, Right
        // 可以调用Enum类的方法

        // 枚举实例的toString方法默认获取枚举值的名字
        System.out.println(Direction.Up); // Up

        // 枚举实例的ordinal方法获取枚举值的序号, 默认从0开始
        System.out.println(Direction.Right.ordinal()); // 3

        // 枚举实例的name方法获取枚举值的名字
        System.out.println(Direction.Right.name()); // Right

        // 静态valueOf方法通过枚举值的名字获取枚举值
        System.out.println(Direction.valueOf("Right")); // Right

        // 静态values方法获取所有枚举值
        Direction[] values = Direction.values();
        System.out.println(Arrays.toString(values)); // [Up, Down, Left, Right]


        // 带有构造器的枚举类, 访问时会逐个调用构造函数实例化
        System.out.println(Size.SMALL);
    }
}

/**
 * 基本的枚举类
 * 其中的每个枚举值都相当于一个枚举类的实对象, 会在访问时全部被实例化
 * 默认继承了java.lang.Enum抽象类
 */
enum Direction {
    Up, Down, Left, Right
}

/**
 * 带有构造器的枚举类
 */
enum Size {
    // 带有构造器的枚举. 此时下面的每个枚举值都相当于创建了一个实例, 会调用构造函数
    // 枚举值必须放在最前面, 否则编译不通过
    SMALL("S", "小码"),
    MEDIUM("M", "中码"),
    LARGE("L", "大码"),
    EXTRA_LARGE("XL", "加大码");

    final String label;
    final String desc;

    Size(String label, String desc) {
        System.out.format("枚举构造器被调用了: %s, %s\n", label, desc);
        this.label = label;
        this.desc = desc;
    }

    // toString默认返回枚举值的名字, 也就是SMALL, MEDIUM, LARGE, EXTRA_LARGE
    @Override
    public String toString() {
        return String.format("{label='%s', desc='%s'}", label, desc);
    }
}