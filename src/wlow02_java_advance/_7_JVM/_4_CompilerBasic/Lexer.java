package wlow02_java_advance._7_JVM._4_CompilerBasic;

import java.io.*;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 简单的词法分析器 <br>
 * 能够处理: <br>
 * <ul>
 *     <li>标识符以及关键字</li>
 *     <li>整数常量</li>
 *     <li>标点符号</li>
 * </ul>
 */
public class Lexer {
    // 读取的全部文本
    String text;
    // 当前读到的字符. 为text中的索引, 从0开始
    int index;
    Character currentChar;
    List<Token> tokens;

    // token类型的值的表, 用于搜索匹配
    static final List<TokenType> tokenTypeValues = Arrays.stream(TokenType.values()).collect(Collectors.toList());
    // 符号串, 用于判断字符是否是符号
    static final String symbols = "!\"#$%&'()*+,-./:;<=>?@[\\]^_`{|}~";

    // 当前读取到的token的行号, 列号(都从1开始)
    // 方便出错的时候抛出异常
    int line = 1;
    int column = 1;

    public Lexer(String text) {
        this.text = text;
        index = 0;
        // 文件为空或者只包含空白字符时不处理. currentChar为null时跳过while循环
        if (!text.isBlank()) {
            currentChar = text.charAt(index);
        }
        tokens = new ArrayList<>();
    }

    /**
     * 移动index以及更新currentChar使其指向下一个字符. EOF时currentChar设置为null
     */
    private void next() {
        // 先处理不同操作系统下的换行符
        if (currentChar == '\r') {
            // Mac下的换行符为\r
            // Windows下的换行符为\r\n
            if (index + 1 < text.length() && text.charAt(index + 1) == '\n') {
                index++;
            }
            line++;
            column = 0;
        } else if (currentChar == '\n') {
            // Linux下的换行符为\n
            line++;
            column = 0;
        }

        index++;
        if (index > text.length() - 1) {
            currentChar = null;
        } else {
            currentChar = text.charAt(index);
            column++;
        }
    }

    // 跳过连续的空白符, 包括换行符
    private void skipWhitespace() {
        while (currentChar != null && Character.isWhitespace(currentChar)) {
            next();
        }
    }

    // 整数的token
    private Token integerToken() {
        int columnTemp = column;
        StringBuilder value = new StringBuilder();

        while (currentChar != null && Character.isDigit(currentChar)) {
            value.append(currentChar);
            next();
        }

        return new Token(TokenType.INTEGER, value.toString(), line, column, column - columnTemp);
    }

    // 标识符或者关键字的token
    private Token identifierOrKeywordToken() {
        int columnTemp = column;
        StringBuilder value = new StringBuilder();

        while (currentChar != null && Character.isUnicodeIdentifierPart(currentChar)) {
            value.append(currentChar);
            next();
        }

        // 判断是关键字还是一般标识符
        TokenType type;
        Token token = new Token(null, value.toString(), line, column, column - columnTemp);
        if ((type = findTypeByValue(value.toString())) != null) {
            token.type = type;
        } else {
            token.type = TokenType.IDENTIFIER;
        }
        return token;
    }

    /**
     * 读取标点符号
     * @return 符号的长度. 不是符号不合法时返回-1
     */
    private int readSymbol() {
        if (text.startsWith("==", index) ||
            text.startsWith("!=", index) ||
            text.startsWith("<=", index) ||
            text.startsWith(">=", index)) {
            return 2;
        }
        if (symbols.indexOf(currentChar) >= 0) {
            return 1;
        }
        return -1;
    }

    // 根据值查找枚举
    private TokenType findTypeByValue(String value) {
        for (TokenType tokenType : tokenTypeValues) {
            if (tokenType.value.equals(value)) {
                return tokenType;
            }
        }
        return null;
    }

    // 根据currentChar生成下一个token
    private Token getNextToken() {
        while (currentChar != null) {
            // 跳过连续的空白字符或者换行符
            if (Character.isWhitespace(currentChar)) {
                skipWhitespace();
                continue;
            }

            // 数字. 目前只会处理整数
            if (Character.isDigit(currentChar)) {
                return integerToken();
            }

            // 标识符或者关键字
            if (Character.isUnicodeIdentifierStart(currentChar)) {
                return identifierOrKeywordToken();
            }

            // 非字母符号
            int symbolLength = readSymbol();
            if (symbolLength > -1) {
                Token token;
                TokenType type;
                if (symbolLength == 2) {
                    String value = text.substring(index, index + 2);
                    token = new Token(findTypeByValue(value), value, line, column, 2);
                    next();next();
                    return token;
                } else if (symbolLength == 1 && (type = findTypeByValue(String.valueOf(currentChar))) != null) {
                    token = new Token(type, String.valueOf(currentChar), line, column, 1);
                    next();
                    return token;
                } else {
                    error("invalid token");
                }
            } else {
                error("invalid token");
            }
        }

        return new Token(TokenType.EOF, null, line, column, 0);
    }

    private List<Token> getAllToken() {
        Token token = getNextToken();
        tokens.add(token);
        while (token.type != TokenType.EOF) {
            token = getNextToken();
            tokens.add(token);
        }
        return tokens;
    }

    private void error(String message) {
        System.out.printf("%s at: line %d, column %d", message, line, column);
    }

    static class Token {
        TokenType type;
        String value;
        int line;
        int column;
        int length;

        public Token() {}
        public Token(TokenType type, String value, int line, int column, int length) {
            this.type = type;
            this.value = value;
            this.line = line;
            this.column = column;
            this.length = length;
        }
    }

    public static void main(String[] args) {
        String path = "IOPractice/c-text";
        String inputText;

        try {
            inputText = Files.readString(new File(path).toPath());
        } catch (IOException e) {
            System.err.println("读取文件出错");
            return;
        }

        Lexer lexer = new Lexer(inputText);
        List<Token> allToken = lexer.getAllToken();
        allToken.forEach(token -> System.out.printf("%s: %s (%d %d, %d)\n", token.value, token.type, token.line, token.column, token.length));
    }
}
