package wlow02_java_advance._7_JVM._4_CompilerBasic.symbol;

/**
 * 用于记录当前函数的局部变量的总大小 <br>
 * 通过记录所有局部变量的累积大小, 帮助管理局部变量的栈帧 <br>
 * 用于生成汇编代码时, 为局部变量分配栈空间
 */
public class Offset {
    public static int sum = -999;
}
