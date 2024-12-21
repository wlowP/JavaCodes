package wlow02_java_advance._7_JVM._4_CompilerBasic.ASTNode;

import wlow02_java_advance._7_JVM._4_CompilerBasic.Token;
import wlow02_java_advance._7_JVM._4_CompilerBasic.symbol.ParameterSymbol;
import wlow02_java_advance._7_JVM._4_CompilerBasic.symbol.Symbol;
import wlow02_java_advance._7_JVM._4_CompilerBasic.symbol.VariableSymbol;

/**
 * 变量节点
 */
public class Variable extends ASTNode{
    // 变量的标识符的对应token
    public Token token;
    // 变量名
    public String value;
    // 语义分析的符号
    public ParameterSymbol symbol;

    public Variable(Token token) {
        this.token = token;
        this.value = token.value.toString();
    }
}
