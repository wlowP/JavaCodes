package wlow02_java_advance._7_JVM._4_CompilerBasic.symbol;

import wlow02_java_advance._7_JVM._4_CompilerBasic.ASTNode.Type;

// 符号类的基类, 用于表示语义分析的符号表中的符号
public class Symbol {
    // 符号名
    String name;
    // 符号类型
    Type type;

    public Symbol() {}

    public Symbol(String name, Type type) {
        this.name = name;
        this.type = type;
    }
}
