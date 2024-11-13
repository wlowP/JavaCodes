package wlow02_java_advance._7_JVM._4_CompilerBasic.ASTNode;

/**
 * 形参节点
 */
public class FormalParameter extends ASTNode{
    // 形参的类型节点
    ASTNode type;
    // 形参的变量节点
    ASTNode variable;

    public FormalParameter(ASTNode type, ASTNode variable) {
        this.type = type;
        this.variable = variable;
    }
}
