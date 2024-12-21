package wlow02_java_advance._7_JVM._4_CompilerBasic.ASTNode;

import wlow02_java_advance._7_JVM._4_CompilerBasic.symbol.ParameterSymbol;
import wlow02_java_advance._7_JVM._4_CompilerBasic.symbol.Symbol;

/**
 * 形参节点
 */
public class FormalParameter extends ASTNode{
    // 形参的类型节点
    public ASTNode type;
    // 形参的变量节点
    public ASTNode parameterNode;
    // 形参的语义符号
    public ParameterSymbol parameterSymbol;

    public FormalParameter(ASTNode type, ASTNode parameterNode) {
        this.type = type;
        this.parameterNode = parameterNode;
    }
}
