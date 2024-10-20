package wlow02_java_advance._7_JVM._4_CompilerBasic;

import java.io.*;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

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

    // 符号串, 用于判断字符是否是符号
    static final String symbols = "!\"#$%&'()*+,-./:;<=>?@[\\]^_`{|}~";

    // 当前读取到的token的行号, 列号(都从1开始)
    // 方便出错的时候抛出异常
    int line = 1;
    int column = 1;

    public Lexer(String text) {
        // 末尾加一个换行符当哨兵以免在某些情况下要额外判断
        this.text = text.concat("\n");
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
        // 先处理不同操作系统下的换行符 Linux -> \n, Mac -> \r, Windows -> \r\n
        if (currentChar == '\n' || currentChar == '\r') {
            if (index + 1 < text.length() && text.charAt(index + 1) == '\n') {
                index++;
            }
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
        if ((type = TokenType.getByValue(value.toString())) != null) {
            token.type = type;
        } else {
            token.type = TokenType.IDENTIFIER;
        }
        return token;
    }

    /**
     * 读取符号长度
     * @return 符号的长度. 不是符号不合法时返回-1
     */
    private int readSymbolLength() {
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

    // 符号的token
    private Token symbolToken(int symbolLength) {
        if (symbolLength > -1) {
            Token token;
            TokenType type;
            if (symbolLength == 2) {
                String value = text.substring(index, index + 2);
                token = new Token(TokenType.getByValue(value), value, line, column, 2);
                next();next();
                return token;
            } else if (symbolLength == 1 && (type = TokenType.getByValue(String.valueOf(currentChar))) != null) {
                token = new Token(type, String.valueOf(currentChar), line, column, 1);
                next();
                return token;
            }
            return null;
        }
        return null;
    }

    // 判断是否是注释开头, 并返回注释的类型
    private CommentType readCommentStart() {
        if (text.startsWith("//", index)) {
            return CommentType.LINE;
        } else if (text.startsWith("/**", index)) {
            return CommentType.DOC;
        } else if (text.startsWith("/*", index)) {
            return CommentType.BLOCK;
        }
        return null;
    }

    // 跳过注释
    private void skipComment(CommentType commentType) {
        String commentEnd;
        switch (commentType) {
            case LINE -> {
                commentEnd = "\n";
                int endIndex = text.indexOf(commentEnd, index);
                // endIndex一定不等于-1, 因为text末尾一定有一个哨兵换行符
                index = endIndex + 1;
                column = 1;
                line++;
                currentChar = text.charAt(index);
            }
            case BLOCK, DOC -> {
                commentEnd = "*/";
                int endIndex = text.indexOf(commentEnd, index);
                if (endIndex == -1) {
                    error("未闭合的注释");
                    // 直接结束处理
                    currentChar = null;
                    return;
                }
                while (!text.startsWith(commentEnd, index)) {
                    next();
                }
                // 跳过"*/"本身
                for (int i = 0; i < commentEnd.length(); i++) {
                    next();
                }
            }
            case null -> {}
        }
    }

    // 根据currentChar生成下一个token
    private Token getNextToken() {
        while (currentChar != null) {
            // 跳过连续的空白字符或者换行符
            if (Character.isWhitespace(currentChar)) {
                skipWhitespace();
                continue;
            }

            // 标识符或者关键字
            if (Character.isUnicodeIdentifierStart(currentChar)) {
                return identifierOrKeywordToken();
            }

            // 数字. 目前只会处理整数
            if (Character.isDigit(currentChar)) {
                return integerToken();
            }

            // 忽略注释
            CommentType commentType = readCommentStart();
            if (commentType != null) {
                skipComment(commentType);
                continue;
            }

            // 非字母符号
            Token symbol = symbolToken(readSymbolLength());
            if (symbol != null) {
                return symbol;
            }

            error("意外的符号");
        }

        // 跳出循环时说明文件处理完毕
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

    /**
     * 注释类型. 行注释, 块注释, 文档注释
     */
    enum CommentType {
        LINE, BLOCK, DOC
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
        System.out.println("tokens: " + allToken.size());
    }
}
