package wlow02_java_advance._7_JVM._4_CompilerBasic.ASTNode;

import wlow02_java_advance._7_JVM._4_CompilerBasic.Token;

/**
 * return语句节点
 */
public class Return extends ASTNode{
    // return的token本身. 包含行号列号信息
    public Token token;
    // return返回的表达式
    public ASTNode right;
    // return所在的函数名称
    public String functionName;

    public Return(Token token, ASTNode right, String functionName) {
        this.token = token;
        this.right = right;
        this.functionName = functionName;
    }
}
