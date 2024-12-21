package wlow02_java_advance._7_JVM._4_CompilerBasic;

import wlow02_java_advance._7_JVM._4_CompilerBasic.ASTNode.*;
import wlow02_java_advance._7_JVM._4_CompilerBasic.ASTNode.Number;
import wlow02_java_advance._7_JVM._4_CompilerBasic.exception.SemanticAnalyzerException;
import wlow02_java_advance._7_JVM._4_CompilerBasic.symbol.*;

import java.util.List;

public class SemanticAnalyzer extends NodeVisitor {
    // visitor当前所在作用域
    ScopedSymbolTable currentScope;

    private final boolean DEBUG;

    public SemanticAnalyzer(boolean DEBUG) {
        // 全局作用域, 作用域级别为0, 包含全局变量和函数
        currentScope = new ScopedSymbolTable(
                "global",
                0,
                null
        );
        this.DEBUG = DEBUG;
    }

    // 用于打印调试信息
    private void debug(String message) {
        if (DEBUG) {
            System.out.println(message);
        }
    }

    private void error(String message, Token token) {
        throw new SemanticAnalyzerException(message, token);
    }

    // 遍历单元运算符节点
    private void visitUnaryOpNode(UnaryOp node) {}

    // 遍历返回节点
    private void visitReturnNode(Return node) {
        visit(node.right);
    }

    // 遍历二元运算符节点
    private void visitBinaryOpNode(BinaryOp node) {
        visit(node.left);
        visit(node.right);
    }

    // 遍历赋值节点
    private void visitAssignNode(Assign node) {
        // 确保赋值节点的左边是一个变量节点(类型为Variable)
        Variable left = castNode(node.left);
        if (left.token.type != TokenType.IDENTIFIER) {
            error("赋值节点的左侧节点不是一个变量或标识符", left.token);
            return;
        }
        visit(node.left);
        visit(node.right);
    }

    // 遍历If节点
    private void visitIfNode(If node) {
        visit(node.condition);
        if (node.thenStatement != null) {
            visit(node.thenStatement);
        }
        if (node.elseStatement != null) {
            visit(node.elseStatement);
        }
    }

    // 遍历代码块节点
    private void visitBlockNode(Block node) {
        String blockName = currentScope.scopeName + " block" + (currentScope.scopeLevel + 1);
        debug("进入作用域: " + blockName);
        currentScope = new ScopedSymbolTable(
                blockName,
                currentScope.scopeLevel + 1,
                currentScope
        );
        for (ASTNode statementNode : node.statementNodes) {
            visit(statementNode);
        }

        currentScope = currentScope.enclosingScope;
        debug("离开作用域: " + blockName);
    }

    // 遍历数字节点
    private void visitNumberNode(Number node) {}

    // 遍历变量节点
    private void visitVariableNode(Variable node) {
        Symbol variableSymbol = currentScope.lookup(node.value, false);
        if (variableSymbol == null) {
            error("语义错误: 变量未定义: " + node.value, node.token);
        } else {
            node.symbol = variableSymbol;
        }
    }

    // 遍历变量声明节点
    private void visitVariableDeclarationNode(VariableDeclaration node) {
        Offset.sum += 8;
        Type type = castNode(node.type);
        Variable variable = castNode(node.variable);
        VariableSymbol variableSymbol = new VariableSymbol(
                variable.value,
                type,
                -Offset.sum
        );
        currentScope.insert(variableSymbol);
    }

    // 遍历形参节点
    private void visitFormalParameterNode(FormalParameter node) {
        Offset.sum += 8;
        Type type = castNode(node.type);
        Variable parameter = castNode(node.parameterNode);
        ParameterSymbol parameterSymbol = new ParameterSymbol(
                parameter.value,
                type,
                -Offset.sum
        );
        currentScope.insert(parameterSymbol);
        // 将形参的语义符号保存到形参节点中
        node.parameterSymbol = parameterSymbol;
    }

    // 遍历函数声明节点
    private void visitFunctionDefinitionNode(FunctionDefinition node) {
        // 初始化每个函数的栈偏移量
        Offset.sum = 0;
        FunctionSymbol functionSymbol = new FunctionSymbol(node.functionName, null, null);
        currentScope.insert(functionSymbol);

        // 创建一个新的作用域, 对应函数的作用域
        currentScope = new ScopedSymbolTable(
                node.functionName,
                currentScope.scopeLevel + 1,
                currentScope
        );

        // 将函数形参插入到函数作用域对应的符号表中
        for (ASTNode param : node.formalParameters) {
            visit(param);
        }

        // 遍历函数体
        visit(node.block);

        node.offset = Offset.sum;

        // 离开函数作用域
        currentScope = currentScope.enclosingScope;

        // 由解释器在执行过程调用时访问
        functionSymbol.blockNode = node.block;
    }

    // 遍历函数调用节点
    private void visitFunctionCallNode(FunctionCall node) {}

    // 语义分析入口
    public void semanticAnalyze(List<ASTNode> trees) {
        // 遍历所有AST根节点(树)并构建符号表
        for (ASTNode tree : trees) {
            visit(tree);
        }
    }
}
