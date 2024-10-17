package wlow02_java_advance._7_JVM._4_CompilerBasic;

public enum TokenType {
    // 标点符号, 运算符
    PLUS("+"),
    MINUS("-"),
    MULTIPLY("*"),
    DIVIDE("/"),
    ASSIGN("="),
    LT("<"),
    GT(">"),
    EQ("="),
    NE("!="),
    GE(">="),
    LE("<="),
    LPAREN("("),
    RPAREN(")"),
    LBRACE("{"),
    RBRACE("}"),
    LBRACKET("["),
    RBRACKET("]"),
    COMMA(","),
    SEMICOLON(";"),
    // 关键字
    IF("if"),
    ELSE("else"),
    WHILE("while"),
    FOR("for"),
    BREAK("break"),
    CONTINUE("continue"),
    DO("do"),
    SWITCH("switch"),
    CASE("case"),
    RETURN("return"),
    // 基本数据类型
    INT("int"),
    // 多值类型
    IDENTIFIER("IDENTIFIER"),
    INTEGER("INTEGER"),
    // 其他
    EOF("EOF");

    final String value;

    TokenType(String value) {
        this.value = value;
    }
}
