package wlow02_java_advance._7_JVM._4_CompilerBasic;

import java.util.List;

/**
 * 语法分析器 <br>
 * 用于解析词法分析器生成的token并将其转换为抽象语法树节点
 */
public class Parser {
    /**
     * 内部组合的词法分析器. 词法分析器应当作为语法分析器的一部分
     */
    private Lexer lexer;
    /**
     * 当前处理到的token
     */
    private Token currentToken;
    /**
     * 当前处理的函数名称
     */
    private String currentFunctionName;

    public Parser(Lexer lexer) {
        this.lexer = lexer;
        currentToken = lexer.getNextToken();
        currentFunctionName = "";
    }

    private void error() {

    }
}
