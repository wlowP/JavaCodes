package wlow02_java_advance._7_JVM._4_CompilerBasic.ASTNode;

import wlow02_java_advance._7_JVM._4_CompilerBasic.Token;

/**
 * 赋值节点
 */
public class Assign extends ASTNode{
    // 被赋值的变量
    public ASTNode left;
    // 赋值符号的token
    public Token op;
    // 赋值的表达式
    public ASTNode right;

    public Assign(ASTNode left, Token op, ASTNode right) {
        this.left = left;
        this.op = op;
        this.right = right;
    }
}
