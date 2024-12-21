package wlow02_java_advance._7_JVM._4_CompilerBasic.ASTNode;

import wlow02_java_advance._7_JVM._4_CompilerBasic.Token;

/**
 * 一元运算符节点 <br>
 */
public class UnaryOp extends ASTNode{
    // 运算符的token
    public Token op;
    // 右操作数
    public ASTNode right;

    public UnaryOp(Token op, ASTNode right) {
        this.op = op;
        this.right = right;
    }
}
