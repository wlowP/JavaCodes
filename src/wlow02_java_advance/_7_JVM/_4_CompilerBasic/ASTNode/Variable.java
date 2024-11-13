package wlow02_java_advance._7_JVM._4_CompilerBasic.ASTNode;

import wlow02_java_advance._7_JVM._4_CompilerBasic.Token;

/**
 * 变量节点
 */
public class Variable extends ASTNode{
    // 变量的标识符的对应token
    Token token;
    // 变量名
    String value;

    public Variable(Token token) {
        this.token = token;
        this.value = token.value.toString();
    }
}
