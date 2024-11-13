package wlow02_java_advance._7_JVM._4_CompilerBasic;

/**
 * 词法分析器解析出的Token类型
 */
public class Token {
    public TokenType type;
    // token的值全部当做字符串存储在内存中
    public Object value;
    public int line;
    public int column;
    public int length;

    public Token() {}
    public Token(TokenType type, Object value, int line, int column, int length) {
        this.type = type;
        this.value = value;
        this.line = line;
        this.column = column;
        this.length = length;
    }
}
