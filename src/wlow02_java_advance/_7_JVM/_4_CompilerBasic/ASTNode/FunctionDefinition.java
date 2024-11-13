package wlow02_java_advance._7_JVM._4_CompilerBasic.ASTNode;

import java.util.List;

/**
 * 函数定义节点
 */
public class FunctionDefinition extends ASTNode{
    // 函数返回值类型
    ASTNode type;
    // 函数名
    String functionName;
    // 形参节点列表
    List<ASTNode> formalParameters;
    // 函数体代码块节点
    ASTNode block;
    // 偏移量, 在语义分析时使用
    int offset = 0;

    public FunctionDefinition(ASTNode type, String functionName, ASTNode block, List<ASTNode> formalParameters) {
        this.type = type;
        this.functionName = functionName;
        this.block = block;
        this.formalParameters = formalParameters;
    }
}
