package wlow02_java_advance._7_JVM._4_CompilerBasic;

import wlow02_java_advance._7_JVM._4_CompilerBasic.ASTNode.*;
import wlow02_java_advance._7_JVM._4_CompilerBasic.exception.ParserException;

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

    /**
     * 如果 {@link #currentToken} 的类型和传入的类型相同, 则将其转到下一个token <br>
     * 类似于 {@link Lexer#next()}
     * @param type 要判断的token类型
     */
    private void next(TokenType type) {
        if (currentToken.type == type) {
            currentToken = lexer.getNextToken();
        } else {
            error("意外的符号 " + currentToken.value);
        }
    }

    /**
     * 将内部lexer的token列表转化为语法节点 <br>
     * 语法规则总和:
     * <pre><code>
     *     program = function_definition*
     *     function_definition = type_specification identifier "(" formal_parameters? ")" block
     *     formal_parameters = formal_parameter ("," formal_parameter)*
     *     formal_parameter = type_specification identifier
     *     type_specification = "int"
     *     block = "{" compound_statement "}"
     *     compound_statement = (variable_declaration | statement)*
     *     statement = expression-statement
     *                 | "return" expression-statement
     *                 | block
     *                 | "if" "(" expression ")" statement ("else" statement)?
     *     variable_declaration = type_specification (identifier ("=" expr)? ("," identifier ("=" expr)?)*)? ";"
     *     expression-statement = expression? ";"
     *     expression = assign
     *     assign = equality ("=" assign)?
     *     equality = relational ("==" relational | "! =" relational)*
     *     relational = add_sub ("<" add_sub | "<=" add_sub | ">" add_sub | ">=" add_sub)*
     *     add_sub = mul_div ("+" mul_div | "-" mul_div)*
     *     mul_div = unary ("*" unary | "/" unary)*
     *     unary = ("+" | "-") primary | primary
     *     primary = "(" expr ")" | identifier args?| num
     *     args = "(" (assign ("," assign)*)? ")"
     * </code></pre>
     * <b>而处理的程序应当只包含若干个函数定义</b> <br>
     * <b>program = function_definition*</b>
     * @return 函数定义节点列表
     */
    public List<FunctionDefinition> parse() {
        return null;
    }

    /**
     * 返回函数定义节点 <br>
     * <pre><code>
     *     函数定义 = 类型标识符 标识符 "(" 形参列表? ")" 代码块
     *     function_definition= type_specification identifier "(" formal_parameters? ")" block
     * </code></pre>
     * @return 函数定义节点
     */
    private FunctionDefinition functionDefinition() {
        return null;
    }

    /**
     * 处理并返回类型节点
     * @return 类型节点
     */
    private Type type() {
        return null;
    }

    /**
     * 读取并返回形参节点列表. <b>形参列表为空时不会执行此函数</b> <br>
     * <pre><code>
     *     形参列表 = 形参 (, 形参)*
     *     formal_parameters = formal_parameter (, formal_parameter)*
     * </code></pre>
     * @return 形参节点列表
     */
    private List<FormalParameter> formalParameters() {
        return null;
    }

    /**
     * 读取并返回单个形参节点 <br>
     * <pre><code>
     *     形参 = 类型标识符 标识符
     *     formal_parameter = type_specification identifier
     * </code></pre>
     * @return 形参节点
     */
    private FormalParameter formalParameter() {
       return null;
    }

    /**
     * <pre><code>
     *     代码块 = "{" 复合语句 "}"
     *     block = "{" compound_statement "}"
     * </code></pre>
     * @return 代码块节点. 如果没有"{"则返回null
     */
    private Block block() {
        return null;
    }

    /**
     * <pre><code>
     *     复合语句 = (变量声明 | 语句)*
     *     compound_statement = (variable_declaration | statement)*
     * </code></pre>
     * @return 变量声明节点 {@link VariableDeclaration} 或者语句节点 {@link #statement()}
     */
    private ASTNode compoundStatement() {
        return null;
    }

    /**
     * 处理变量声明. <b>可以处理连续的变量声明(逗号隔开)</b>
     * <pre><code>
     *     变量声明 = 类型标识符 (标识符 ("," 标识符)*)? ";"
     *     variable_declaration = type_specification (identifier (, identifier)*)? ";"
     * </code></pre>
     * 可以处理空声明(int ;), <b>📌📌📌📌但不支持声明变量的同时赋值</b>
     * @return 变量声明节点列表
     */
    private List<VariableDeclaration> variableDeclarations() {
        return null;
    }

    /**
     * <pre><code>
     *     语句 = 表达式语句
     *        | "return" 表达式语句
     *        | 代码块
     *        | "if" "(" 表达式 ")" 语句 ("else" 语句)?
     *     statement = expression-statement
     *             | "return" expression-statement
     *             | block
     *             | "if" "(" expression ")" statement ("else" statement)?
     * </code></pre>
     * @return 返回语句节点 或 代码块节点 或 if语句节点 或 表达式语句节点
     */
    private ASTNode statement() {
        return null;
    }

    /**
     * 处理表达式语句节点. 如果遇到空语句(只有一个分号), 返回null
     * <pre><code>
     *     表达式语句 = 表达式? ";"
     *     expression-statement = expression? ";"
     * </code></pre>
     * @return 表达式节点 或 null
     */
    private ASTNode expressionStatement() {
        return null;
    }

    /**
     * 处理表达式. 目前只能处理复制表达式
     * <pre><code>
     *     表达式 = 赋值表达式
     *     expression = assign
     * </code></pre>
     * @return 赋值表达式节点
     */
    private ASTNode expression() {
        return assign();
    }

    /**
     * <pre><code>
     *     赋值表达式 = 等式 ("=" 赋值表达式)?
     *     assign = equality ("=" ass
     * </code></pre>
     * @return 等式节点 或 赋值表达式节点
     */
    private ASTNode assign() {
        return null;
    }

    /**
     * <pre><code>
     *     等式 = 关系式 ("==" 关系式 | "!=" 关系式)*
     *     equality = relational ("==" relational | "!=" relational)*
     * </code></pre>
     * @return 等式节点
     */
    private ASTNode equality() {
        return null;
    }

    /**
     * <pre><code>
     *     关系式 = 加减式 ("<" 加减式 | "<=" 加减式 | ">" 加减式 | ">=" 加减式)*
     *     relational = add_sub ("<" add_sub | "<=" add_sub | ">" add_sub | ">=" add_sub)*
     * </code></pre>
     * @return 关系式节点
     */
    private ASTNode relational() {
        return null;
    }

    /**
     * <pre><code>
     *     加减式 = 乘除式 ("+" 乘除式 | "-" 乘除式)*
     *     add-sub = mul_div ("+" mul_div | "-" mul_div)*
     * </code></pre>
     * @return 加减式节点
     */
    private ASTNode addSub() {
        return null;
    }

    /**
     * <pre><code>
     *     乘除式 = 一元运算 ("*" 一元运算 | "/" 一元运算)*
     *     mul_div = unary ("*" unary | "/" unary)*
     * </code></pre>
     * 📌📌赋值表达式等号左边的单个变量也算乘除式
     * @return 乘除式节点
     */
    private ASTNode mulDiv() {
        return null;
    }

    /**
     * <pre><code>
     *     一元运算 = ("+" | "-") 一元运算 | 基本量
     *     unary = ("+" | "-") unary | primary
     * </code></pre>
     * @return 一元运算节点
     */
    private ASTNode unary() {
        return null;
    }

    /**
     * <pre><code>
     *     基本量 = "(" 表达式 ")" | 标识符 ("(" 赋值表达式 ("," 赋值表达式)* ")")? | 数字常量
     *         (第二种情况是单个标识符或者函数调用)
     *     primary = "(" expr ")" | identifier args? | num
     *         (形参列表由赋值表达式组成)
     *     args = "(" (assign ("," assign)*)? ")"
     * </code></pre>
     * @return
     */
    private ASTNode primary() {
        return null;
    }

    private void error(String message) {
        throw new ParserException(message);
    }
}
