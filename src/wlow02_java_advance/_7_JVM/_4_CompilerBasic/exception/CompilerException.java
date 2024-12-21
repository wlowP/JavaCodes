package wlow02_java_advance._7_JVM._4_CompilerBasic.exception;

import wlow02_java_advance._7_JVM._4_CompilerBasic.Token;

public class CompilerException extends RuntimeException {
    /**
     * 当前读取到的token的行号, 列号(都从1开始) <br>
     * 方便出错的时候抛出异常
     */
    // 静态属性能够被直接继承, 子类可以直接访问
    public static int line = 1;
    public static int column = 1;

    // showPosition为true时, 会显示出错的位置的行号和列号
    public CompilerException(String message, boolean showPosition) {
        super(showPosition ? String.format("%s 位置: line %d, column %d", message, line, column) : message);
    }

    public CompilerException(String message, Token token) {
        super(String.format("%s 位置: line %d, column %d", message, token.line, token.column));
    }
}
