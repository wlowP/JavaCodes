package wlow02_java_advance._7_JVM._4_CompilerBasic.symbol;

import wlow02_java_advance._7_JVM._4_CompilerBasic.ASTNode.Type;

public class VariableSymbol extends Symbol {
    // 变量在栈中的偏移量
    public int offset;

    public VariableSymbol(String variableName, Type type, int offset) {
        // 此时super.name为变量名, super.type为变量类型
        super(variableName, type);
        this.offset = offset;
    }
}
