package wlow02_java_advance._7_JVM._4_CompilerBasic.ASTNode;

import wlow02_java_advance._7_JVM._4_CompilerBasic.Token;

import java.util.List;

/**
 * 代码块节点
 */
public class Block extends ASTNode{
    // 首尾包着的大括号的token
    Token left;
    Token right;
    // 代码块中的语句列表
    List<ASTNode> statementNodes;

    public Block(Token left, Token right, List<ASTNode> statementNodes) {
        this.left = left;
        this.right = right;
        this.statementNodes = statementNodes;
    }
}
