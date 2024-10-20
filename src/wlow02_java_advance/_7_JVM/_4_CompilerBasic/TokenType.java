package wlow02_java_advance._7_JVM._4_CompilerBasic;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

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

    static final List<TokenType> tokenTypeValues = Arrays.stream(TokenType.values()).collect(Collectors.toList());

    static TokenType getByValue(String value) {
        for (TokenType tokenType : tokenTypeValues) {
            if (tokenType.value.equals(value)) {
                return tokenType;
            }
        }
        return null;
    }

    TokenType(String value) {
        this.value = value;
    }
}
