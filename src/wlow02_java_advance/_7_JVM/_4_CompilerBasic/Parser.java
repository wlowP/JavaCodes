package wlow02_java_advance._7_JVM._4_CompilerBasic;

import wlow02_java_advance._7_JVM._4_CompilerBasic.ASTNode.*;
import wlow02_java_advance._7_JVM._4_CompilerBasic.ASTNode.Number;
import wlow02_java_advance._7_JVM._4_CompilerBasic.exception.ParserException;

import java.util.ArrayList;
import java.util.List;

/**
 * 语法分析器 <br>
 * 用于解析词法分析器生成的token并将其转换为抽象语法树节点
 */
public class Parser {
    /**
     * 内部组合的词法分析器. 词法分析器应当作为语法分析器的一部分
     */
    private final Lexer lexer;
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
     * @param expected 要判断的token类型
     */
    private void eat(TokenType expected) {
        if (currentToken.type == expected) {
            currentToken = lexer.getNextToken();
        } else {
            error("意外的符号: " + currentToken.value + ". 应当为: " + expected.value);
        }
    }

    /**
     * 将内部lexer的token列表转化为语法节点, 并组成AST <br>
     * <h2>语法规则总和:</h2>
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
    public List<ASTNode> parse() {
        List<ASTNode> functionDefinitionNodes = new ArrayList<>();
        while (currentToken.type != TokenType.EOF) {
            ASTNode function = functionDefinition();
            functionDefinitionNodes.add(function);
        }

        return functionDefinitionNodes;
    }

    /**
     * 返回函数定义节点 <br>
     * <pre><code>
     *     函数定义 = 类型标识符 标识符 "(" 形参列表? ")" 代码块
     *     function_definition= type_specification identifier "(" formal_parameters? ")" block
     * </code></pre>
     * @return 函数定义节点
     */
    private ASTNode functionDefinition() {
        // 函数的返回值类型
        ASTNode returnType = type();

        // 函数名
        Token functionName = currentToken;
        eat(TokenType.IDENTIFIER);
        currentFunctionName = (String) functionName.value;

        // 形参列表, 从"("开始
        eat(TokenType.LPAREN);
        List<ASTNode> formalParameters = new ArrayList<>();
        // 形参列表可以为空
        if (currentToken.type != TokenType.RPAREN) {
            formalParameters = formalParameters();
        }
        eat(TokenType.RPAREN);

        // 函数体, 也就是代码块
        ASTNode block = block();

        return new FunctionDefinition(returnType, currentFunctionName, block, formalParameters);
    }

    /**
     * 处理并返回类型节点 <br>
     * <b>目前只能处理int类型</b>
     * @return 类型节点
     */
    private Type type() {
        Token type = currentToken;
        if (currentToken.type == TokenType.INT) {
            eat(TokenType.INT);
        }
        return new Type(type);
    }

    /**
     * 读取并返回形参节点列表. <b>形参列表为空时不会执行此函数</b> <br>
     * <pre><code>
     *     形参列表 = 形参 (, 形参)*
     *     formal_parameters = formal_parameter (, formal_parameter)*
     * </code></pre>
     * @return 形参节点列表
     */
    private List<ASTNode> formalParameters() {
        List<ASTNode> formalParameters = new ArrayList<>();
        formalParameters.add(formalParameter());
        // 读取完一个形参之后如果没遇到右括号, 说明有其他形参
        while (currentToken.type != TokenType.RPAREN) {
            eat(TokenType.COMMA);
            formalParameters.add(formalParameter());
        }
        return formalParameters;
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
        // 类型标识符
        ASTNode type = type();
        ASTNode parameter = new Variable(currentToken);
        eat(TokenType.IDENTIFIER);
        return new FormalParameter(type, parameter);
    }

    /**
     * <pre><code>
     *     代码块 = "{" 复合语句 "}"
     *     block = "{" compound_statement "}"
     * </code></pre>
     * @return 代码块节点. 如果没有"{"则返回null
     */
    private Block block() {
        // 代码块应当以"{"开始
        Token lb = currentToken;
        eat(TokenType.LBRACE); // "{"
        // 代码块里的复合语句
        List<ASTNode> statementNodes = compoundStatement();
        Token rb = currentToken;
        eat(TokenType.RBRACE); // "}"
        return new Block(lb, statementNodes, rb);
    }

    /**
     * <pre><code>
     *     复合语句 = (变量声明 | 语句)*
     *     compound_statement = (variable_declaration | statement)*
     * </code></pre>
     * @return 变量声明节点 {@link VariableDeclaration} 或者语句节点 {@link #statement()}
     */
    private List<ASTNode> compoundStatement() {
        List<ASTNode> statementNodes = new ArrayList<>();
        while (currentToken.type != TokenType.RBRACE) {
            if (currentToken.type == TokenType.INT) {
                // 变量声明, 目前只能处理int类型
                statementNodes.addAll(variableDeclarations());
            } else {
                // 语句
                ASTNode stmt = statement();
                if (stmt != null) {
                    statementNodes.add(stmt);
                }
            }
        }
        return statementNodes;
    }

    /**
     * 处理变量声明. <b>可以处理连续的变量声明(逗号隔开)</b>
     * <pre><code>
     *     变量声明 = 类型标识符 (标识符 ("," 标识符)*)? ";"
     *     variable_declaration = type_specification (identifier (, identifier)*)? ";"
     * </code></pre>
     * 可以处理空声明(int ;), <b>📌📌📌📌但不支持声明变量的同时赋值</b>
     * @return 变量声明节点的列表
     */
    private List<ASTNode> variableDeclarations() {
        ASTNode type = type();
        // 变量声明语句包含的变量列表. 可以为空
        List<ASTNode> variableNodes = new ArrayList<>();
        // 以分号结束
        while (currentToken.type != TokenType.SEMICOLON) {
            Token variable = currentToken;
            eat(TokenType.IDENTIFIER);
            // 构造变量声明节点, 包含变量节点
            ASTNode variableDeclaration = new VariableDeclaration(type, new Variable(variable));
            variableNodes.add(variableDeclaration);
            // 处理逗号
            if (currentToken.type == TokenType.COMMA) {
                eat(TokenType.COMMA);
            }
        }
        eat(TokenType.SEMICOLON);
        return variableNodes;
    }

    /**
     * <pre><code>
     *     语句 = 表达式语句
     *        | "return" 表达式语句
     *        | 代码块
     *        | "if" "(" 表达式 ")" "then" 语句 ("else" 语句)?
     *     statement = expression-statement
     *             | "return" expression-statement
     *             | block
     *             | "if" "(" expression ")" "then" statement ("else" statement)?
     * </code></pre>
     * @return 返回语句节点 或 代码块节点 或 if语句节点 或 表达式语句节点
     */
    private ASTNode statement() {
        Token cur = currentToken;
        if (cur.type == TokenType.RETURN) {
            // return -> 返回语句
            eat(TokenType.RETURN);
            // 返回语句节点包含return的token本身, 以及返回的表达式节点
            return new Return(cur, expressionStatement(), currentFunctionName);
        } else if (cur.type == TokenType.LBRACE) {
            // { -> 代码块
            return block();
        } else if (cur.type == TokenType.IF) {
            // if -> if语句
            ASTNode condition,
                    thenStatement,
                    elseStatement = null;
            eat(TokenType.IF);
            eat(TokenType.LPAREN);
            condition = expression();
            eat(TokenType.RPAREN);
            eat(TokenType.THEN);
            thenStatement = statement();
            // 可以没有else语句
            if (currentToken.type == TokenType.ELSE) {
                eat(TokenType.ELSE);
                elseStatement = statement();
            }
            return new If(condition, thenStatement, elseStatement);
        } else {
            // 以上情况都不是, 就是表达式语句. 对于空语句(只有分号), 直接返回None
            return expressionStatement();
        }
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
        Token cur = currentToken;
        ASTNode expr = null;
        // 空语句, 即只包含分号的语句( ;), 直接返回null, 上层会忽略处理
        if (cur.type == TokenType.SEMICOLON) {
            eat(TokenType.SEMICOLON);
        } else {
            expr = expression();
            eat(TokenType.SEMICOLON);
        }
        return expr;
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
     *     assign = equality ("=" assign)?
     * </code></pre>
     * 上述产生式可能包含不符合语义的句子, 比如 <br>
     * <code>a + b == c + d = e; </code> <br>
     * <b>📌📌但这些都等到语义分析阶段再做处理</b>
     * @return 等式节点 或 赋值表达式节点
     */
    private ASTNode assign() {
        // 等式的根节点. 可能是一个等式, 也可能是连等式
        ASTNode equalityRoot = equality();
        Token token = currentToken;
        // 如果发现有连等式, 递归处理
        if (token.type == TokenType.ASSIGN) {
            eat(TokenType.ASSIGN);
            equalityRoot = new Assign(equalityRoot, token, assign());
        }
        return equalityRoot;
    }

    /**
     * <pre><code>
     *     等式 = 关系式 ("==" 关系式 | "!=" 关系式)*
     *     equality = relational ("==" relational | "!=" relational)*
     * </code></pre>
     * @return 等式节点
     */
    private ASTNode equality() {
        ASTNode root = relational();
        while (true) {
            Token op = currentToken;
            switch (op.type) {
                case EQ -> {
                    eat(TokenType.EQ);
                    root = new BinaryOp(root, op, relational());
                    continue;
                }
                case NE -> {
                    eat(TokenType.NE);
                    root = new BinaryOp(root, op, relational());
                    continue;
                }
            }
            return root;
        }
    }

    /**
     * <pre><code>
     *     关系式 = 加减式 ("<" 加减式 | "<=" 加减式 | ">" 加减式 | ">=" 加减式)*
     *     relational = add_sub ("<" add_sub | "<=" add_sub | ">" add_sub | ">=" add_sub)*
     * </code></pre>
     * @return 关系式节点
     */
    private ASTNode relational() {
        ASTNode root = addSub();
        while (true) {
            Token op = currentToken;
            switch (op.type) {
                case LT -> {
                    eat(TokenType.LT);
                    root = new BinaryOp(root, op, addSub());
                    continue;
                }
                case LE -> {
                    eat(TokenType.LE);
                    root = new BinaryOp(root, op, addSub());
                    continue;
                }
                case GT -> {
                    eat(TokenType.GT);
                    root = new BinaryOp(root, op, addSub());
                    continue;
                }
                case GE -> {
                    eat(TokenType.GE);
                    root = new BinaryOp(root, op, addSub());
                    continue;
                }
            }
            return root;
        }
    }

    /**
     * <pre><code>
     *     加减式 = 乘除式 ("+" 乘除式 | "-" 乘除式)*
     *     add-sub = mul_div ("+" mul_div | "-" mul_div)*
     * </code></pre>
     * @return 加减式节点
     */
    private ASTNode addSub() {
        // 加减式的根节点
        ASTNode root = mulDiv();
        while (true) {
            Token op = currentToken;
            if (op.type == TokenType.PLUS) {
                eat(TokenType.PLUS);
                root = new BinaryOp(root, op, mulDiv());
                continue;
            } else if (op.type == TokenType.MINUS) {
                eat(TokenType.MINUS);
                root = new BinaryOp(root, op, mulDiv());
                continue;
            }
            return root;
        }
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
        // 乘除式根节点. 最终可能只是一个基本量, 📌也可能是一整个乘除运算树的根节点
        ASTNode root = unary();
        while (true) {
            Token op = currentToken;
            if (op.type == TokenType.MULTIPLY) {
                eat(TokenType.MULTIPLY);
                // 在运算表达式的节点树从下往上构建
                root = new BinaryOp(root, op, unary());
                continue;
            } else if (op.type == TokenType.DIVIDE) {
                eat(TokenType.DIVIDE);
                root = new BinaryOp(root, op, unary());
                continue;
            }
            return root;
        }
    }

    /**
     * <pre><code>
     *     一元运算 = ("+" | "-") 一元运算 | 基本量
     *     unary = ("+" | "-") unary | primary
     * </code></pre>
     * @return 一元运算节点
     */
    private ASTNode unary() {
        Token cur = currentToken;
        // 正负符号的一元运算
        if (cur.type == TokenType.PLUS) {
            eat(TokenType.PLUS);
            return new UnaryOp(cur, unary());
        } else if (cur.type == TokenType.MINUS) {
            eat(TokenType.MINUS);
            return new UnaryOp(cur, unary());
        }
        // 基本量
        return primary();
    }

    /**
     * <pre><code>
     *     基本量 = "(" 表达式 ")" | 标识符 ("(" 赋值表达式 ("," 赋值表达式)* ")")? | 数字常量
     *         (第二种情况是单个标识符或者函数调用)
     *     primary = "(" expr ")" | identifier args? | num
     *         (形参列表由赋值表达式组成)
     *     args = "(" (assign ("," assign)*)? ")"
     * </code></pre>
     * <b>📌📌不符合任意产生式时返回null</b>
     * @return 基本量节点 或 null
     */
    private ASTNode primary() {
        Token cur = currentToken;
        // "(" expr ")"
        // 如果是左括号, 则是一个括号表达式
        if (cur.type == TokenType.LPAREN) {
            eat(TokenType.LPAREN);
            ASTNode expression = expression();
            eat(TokenType.RPAREN);
            return expression;
        }

        // identifier
        // 标识符开头, 可能是变量或者函数调用
        if (cur.type == TokenType.IDENTIFIER) {
            eat(TokenType.IDENTIFIER);
            // Function call
            // 紧跟着一个左括号则是函数调用
            if (currentToken.type == TokenType.LPAREN) {
                String functionName = (String) cur.value;
                eat(TokenType.LPAREN);
                // 实参列表由赋值表达式组成
                // args = "(" (assign ("," assign)*)? ")"
                List<ASTNode> actualParamNodes = new ArrayList<>();
                if (currentToken.type != TokenType.RPAREN) {
                    actualParamNodes.add(assign());
                }
                while (currentToken.type == TokenType.COMMA) {
                    eat(TokenType.COMMA);
                    actualParamNodes.add(assign());
                }
                eat(TokenType.RPAREN);
                return new FunctionCall(functionName, actualParamNodes, cur);
            }
            // variable
            // 只是一个变量
            return new Variable(cur);
        }

        // num 数字常量
        if (cur.type == TokenType.INTEGER) {
            eat(TokenType.INTEGER);
            return new Number(cur);
        }
        return null;
    }

    private void error(String message) {
        throw new ParserException(message, true);
    }
}
