package wlow02_java_advance._7_JVM._4_CompilerBasic;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 词法单元Token的类型
 */
public enum TokenType {
    // 标点符号, 运算符
    PLUS("+"),
    MINUS("-"),
    MULTIPLY("*"),
    DIVIDE("/"),
    ASSIGN("="),
    LT("<"),
    GT(">"),
    EQ("=="),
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
    THEN("then"),
    ELSE("else"),
    WHILE("while"),
    FOR("for"),
    BREAK("break"),
    CONTINUE("continue"),
    DO("do"),
    SWITCH("switch"),
    CASE("case"),
    RETURN("return"),
    // 基本数据类型, 目前只支持int
    INT("int"),
    // 多值类型
    IDENTIFIER("IDENTIFIER"),
    INTEGER("INTEGER"),
    // 其他
    EOF("EOF");

    final String value;

    static final Map<String, TokenType> tokenTypeValues = Arrays.stream(TokenType.values()).collect(Collectors.toMap(
            token -> token.value,
            token -> token
    ));

    /**
     * 根据value获取TokenType. 从预定义好的tokenTypeValues中获取
     */
    static TokenType getByValue(String value) {
        return tokenTypeValues.get(value);
    }

    TokenType(String value) {
        this.value = value;
    }
}
