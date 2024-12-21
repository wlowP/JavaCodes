package wlow02_java_advance._7_JVM._4_CompilerBasic.ASTNode;

import wlow02_java_advance._7_JVM._4_CompilerBasic.Token;

/**
 * 二元运算符节点
 */
public class BinaryOp extends ASTNode{
    // 左右操作数节点
    public ASTNode left;
    public ASTNode right;
    // 二元运算符的token
    public Token op;

    public BinaryOp(ASTNode left, Token op, ASTNode right) {
        this.left = left;
        this.right = right;
        this.op = op;
    }
}
