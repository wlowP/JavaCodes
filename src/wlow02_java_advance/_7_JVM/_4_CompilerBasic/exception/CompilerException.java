package wlow02_java_advance._7_JVM._4_CompilerBasic.exception;

public class CompilerException extends RuntimeException {
    /**
     * 当前读取到的token的行号, 列号(都从1开始) <br>
     * 方便出错的时候抛出异常
     */
    // 静态属性能够被直接继承, 子类可以直接访问
    public static int line = 1;
    public static int column = 1;

    public CompilerException(String message) {
        super(String.format("%s at: line %d, column %d", message, line, column));
    }
}
