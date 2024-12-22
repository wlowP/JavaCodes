package wlow02_java_advance._7_JVM._4_CompilerBasic;

import wlow02_java_advance._7_JVM._4_CompilerBasic.exception.LexerException;

import java.util.ArrayList;
import java.util.List;

import static wlow02_java_advance._7_JVM._4_CompilerBasic.exception.CompilerException.column;
import static wlow02_java_advance._7_JVM._4_CompilerBasic.exception.CompilerException.line;

/**
 * 简单的词法分析器 <br>
 * 能够处理: <br>
 * <ul>
 *     <li>标识符以及关键字</li>
 *     <li>整数常量</li>
 *     <li>标点符号</li>
 *     <li>注释, 包括行注释, 块注释, 文档注释</li>
 * </ul>
 */
public class Lexer {
    // 读取的全部文本
    private final String text;
    // 当前读到的字符. 为text中的索引, 从0开始
    private int index;
    private Character currentChar;
    private final List<Token> tokens;

    // 符号串, 用于判断字符是否是符号
    static final String symbols = "!\"#$%&'()*+,-./:;<=>?@[\\]^_`{|}~";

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
            stopProcess();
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

        return new Token(TokenType.INTEGER, Integer.parseInt(value.toString()), line, column, column - columnTemp);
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

    // 跳转到下一行的开头
    private void skipLine() {
        int lineEndIndex = text.indexOf("\n", index);
        // endIndex一定不等于-1, 因为text末尾一定有一个哨兵换行符
        index = lineEndIndex + 1;
        column = 1;
        line++;
        currentChar = text.charAt(index);
    }

    // 跳过注释
    private void skipComment(CommentType commentType) {
        String commentEnd;
        switch (commentType) {
            case LINE -> skipLine();
            case BLOCK, DOC -> {
                commentEnd = "*/";
                int endIndex = text.indexOf(commentEnd, index);
                if (endIndex == -1) {
                    error(commentType == CommentType.BLOCK ? "未闭合的块注释" : "未闭合的文档注释");
                    stopProcess();
                    return;
                }
                // 块注释或文档注释中间的"* ...."行都可以直接跳过
                while (text.indexOf("\n", index) < endIndex) {
                    skipLine();
                }
                // 结束部分commentEnd后面可能紧跟着代码, 所以直接跳转到结束部分之后
                column = endIndex - index + 1;
                index = endIndex;
                currentChar = text.charAt(index);
                // 跳过"*/"或"**/"本身
                for (int i = 0; i < commentEnd.length(); i++) {
                    next();
                }
            }
            default -> {}
        }
    }

    /**
     * 终止词法处理. 下次调用 {@link #getNextToken()} 将返回EOF
     */
    private void stopProcess() {
        currentChar = null;
    }

    // 根据currentChar生成下一个token
    public Token getNextToken() {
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

        return new Token(TokenType.EOF, null, line, column, 0);
    }

    /**
     * 读取全部token. 仅用于测试Lexer的输出
     */
    public void readTokens() {
        Token token = getNextToken();
        tokens.add(token);
        while (token.type != TokenType.EOF) {
            token = getNextToken();
            tokens.add(token);
        }
    }

    public List<Token> getTokens() {
        return tokens;
    }

    private void error(String message) {
        throw new LexerException(message, true);
    }

    /**
     * 注释类型. 行注释, 块注释, 文档注释
     */
    private enum CommentType {
        LINE, BLOCK, DOC
    }
}
