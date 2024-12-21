package wlow02_java_advance._7_JVM._4_CompilerBasic.ASTNode;

/**
 * if语句节点
 */
public class If extends ASTNode{
    // 条件表达式
    public ASTNode condition;
    // 条件为真时执行的语句
    public ASTNode thenStatement;
    // 条件为假时执行的语句
    public ASTNode elseStatement;

    public If(ASTNode condition, ASTNode thenStatement, ASTNode elseStatement) {
        this.condition = condition;
        this.thenStatement = thenStatement;
        this.elseStatement = elseStatement;
    }
}
