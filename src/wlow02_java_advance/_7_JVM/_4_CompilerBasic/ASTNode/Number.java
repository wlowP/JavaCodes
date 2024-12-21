package wlow02_java_advance._7_JVM._4_CompilerBasic.ASTNode;

import wlow02_java_advance._7_JVM._4_CompilerBasic.Token;

/**
 * 数字节点
 */
public class Number extends ASTNode{
    // 数字字面量对应的token
    public Token token;
    // 数字的值
    public Object value;

    public Number(Token token) {
        this.token = token;
        this.value = token.value;
    }
}
