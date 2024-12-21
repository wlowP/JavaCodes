package wlow02_java_advance._7_JVM._4_CompilerBasic.ASTNode;

/**
 * 变量声明节点
 */
public class VariableDeclaration extends ASTNode{
    // 变量类型节点
    public ASTNode type;
    // 变量节点
    public ASTNode variable;

    public VariableDeclaration(ASTNode type, ASTNode variable) {
        this.type = type;
        this.variable = variable;
    }
}
