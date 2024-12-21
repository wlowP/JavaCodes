package wlow02_java_advance._7_JVM._4_CompilerBasic.symbol;

import wlow02_java_advance._7_JVM._4_CompilerBasic.ASTNode.Type;

// 函数参数符号
public class ParameterSymbol extends Symbol{
    // 参数在栈中的偏移量
    public int offset;

    public ParameterSymbol(String paramName, Type type, int offset) {
        // 此时super.name为参数名, super.type为参数类型
        super(paramName, type);
        this.offset = offset;
    }
}
