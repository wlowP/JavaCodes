package wlow02_java_advance._7_JVM._4_CompilerBasic;

public class Token {
    public TokenType type;
    public String value;
    public int line;
    public int column;
    public int length;

    public Token() {}
    public Token(TokenType type, String value, int line, int column, int length) {
        this.type = type;
        this.value = value;
        this.line = line;
        this.column = column;
        this.length = length;
    }
}
