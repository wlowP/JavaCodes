package wlow02_java_advance._7_JVM._4_CompilerBasic.ASTNode;

import wlow02_java_advance._7_JVM._4_CompilerBasic.Token;

/**
 * 类型节点
 */
public class Type extends ASTNode{
    // 类型关键字对应的token
    public Token token;
    // 类型关键字的值(比如 int)
    public String value;

    public Type(Token token) {
        this.token = token;
        this.value = token.value.toString();
    }
}
