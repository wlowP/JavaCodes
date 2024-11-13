package wlow02_java_advance._7_JVM._4_CompilerBasic.ASTNode;

import wlow02_java_advance._7_JVM._4_CompilerBasic.Token;

import java.util.List;

/**
 * 函数调用节点
 */
public class FunctionCall extends ASTNode{
    // 函数名
    String functionName;
    // 实参列表
    List<ASTNode> actualParameterNodes;
    // 函数名对应的标识符的token
    Token token;

    public FunctionCall(String functionName, List<ASTNode> actualParameterNodes, Token token) {
        this.functionName = functionName;
        this.actualParameterNodes = actualParameterNodes;
        this.token = token;
    }
}
