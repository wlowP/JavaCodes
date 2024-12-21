package wlow02_java_advance._7_JVM._4_CompilerBasic;

import wlow02_java_advance._7_JVM._4_CompilerBasic.ASTNode.*;
import wlow02_java_advance._7_JVM._4_CompilerBasic.ASTNode.Number;
import wlow02_java_advance._7_JVM._4_CompilerBasic.symbol.Offset;

import java.text.MessageFormat;
import java.util.List;

/**
 * 代码生成器. <br>
 * 遍历AST, 生成目标代码
 */
public class CodeGenerator extends NodeVisitor {
    // 记录代码生成过程中遇到的If语句的数量
    private int ifCount = 0;

    // 用于传递函数参数的寄存器名称
    private static final String[] PARAMETER_REGISTERS = {"rdi", "rsi", "rdx", "rcx", "r8", "r9"};

    // 将n向上取整到align的最近倍数. 例如, alignTo(5, 8)返回8, alignTo(11, 8)返回16
    private static int alignTo(int n, int align) {
        return ((n + align - 1) / align) * align;
    }

    /**
     * 生成目标代码
     * @param trees 语法树的(根节点)列表
     */
    public void codeGenerate(List<ASTNode> trees) {
        for (ASTNode tree : trees) {
            visit(tree);
        }
    }

    // 生成一段目标代码
    private void emit(String code) {
        System.out.println(code);
    }

    private void emit(String code, Object... args) {
        System.out.println(MessageFormat.format(code, args));
    }

    // 遍历单元运算符节点
    private void visitUnaryOpNode(UnaryOp node) {
        visit(node.right);
        if (node.op.type == TokenType.MINUS) {
            emit("  neg %rax");
        }
    }

    // 遍历返回节点
    private void visitReturnNode(Return node) {
        visit(node.right);
        if (node.token.type == TokenType.RETURN) {
            emit("  jmp .{0}.return", node.functionName);
        }
    }

    // 遍历二元运算符节点
    private void visitBinaryOpNode(BinaryOp node) {
        visit(node.right);
        emit("  push %rax");
        visit(node.left);
        emit("  pop %rdi");

        switch (node.op.type) {
            case PLUS -> emit("  add %rdi, %rax");
            case MINUS -> emit("  sub %rdi, %rax");
            case MULTIPLY -> emit("  imul %rdi, %rax");
            case DIVIDE -> {
                emit("  cqo");
                emit("  idiv %rdi");
            }
            case EQ -> {
                emit("  cmp %rdi, %rax");
                emit("  sete %al");
                emit("  movzb %al, %rax");
            }
            case NE -> {
                emit("  cmp %rdi, %rax");
                emit("  setne %al");
                emit("  movzb %al, %rax");
            }
            case LT -> {
                emit("  cmp %rdi, %rax");
                emit("  setl %al");
                emit("  movzb %al, %rax");
            }
            case GT -> {
                emit("  cmp %rdi, %rax");
                emit("  setg %al");
                emit("  movzb %al, %rax");
            }
            case LE -> {
                emit("  cmp %rdi, %rax");
                emit("  setle %al");
                emit("  movzb %al, %rax");
            }
            case GE -> {
                emit("  cmp %rdi, %rax");
                emit("  setge %al");
                emit("  movzb %al, %rax");
            }
        }
    }

    // 遍历赋值节点
    private void visitAssignNode(Assign node) {
        Variable left = castNode(node.left);
        if (left.token.type == TokenType.IDENTIFIER) {
            // 左值是一个标识符
            emit("  lea {0}(%rbp), %rax", left.symbol.offset);

            emit("  push %rax");

            visit(node.right);
            emit("  pop %rdi");
            emit("  mov %rax, (%rdi)");
        } else {
            error("非左值不能赋值", left.token);
        }
    }

    // 遍历数字节点
    private void visitNumberNode(Number node) {
        emit("  mov ${0}, %rax", node.value);
    }

    // 遍历If节点
    private void visitIfNode(If node) {
        ifCount++;
        visit(node.condition);
        emit("  cmp $0, %rax");
        emit("  je  .L.else.{0}", ifCount);

        if (node.thenStatement != null) {
            visit(node.thenStatement);
        }

        emit("  jmp .L.end.{0}", ifCount);
        emit(".L.else.{0}:", ifCount);

        if (node.elseStatement != null) {
            visit(node.elseStatement);
        }
        emit(".L.end.{0}:", ifCount);
    }

    // 遍历代码块节点
    private void visitBlockNode(Block node) {
        for (ASTNode statementNode : node.statementNodes) {
            visit(statementNode);
        }
    }

    // 遍历变量节点
    private void visitVariableNode(Variable node) {
        // 变量是一个右值
        emit("  lea {0}(%rbp), %rax", node.symbol.offset);
        emit("  mov (%rax), %rax");
    }

    // 遍历变量声明节点
    private void visitVariableDeclarationNode(VariableDeclaration node) {}

    // 遍历形参节点
    private void visitFormalParameterNode(FormalParameter node) {}

    // 遍历函数调用节点
    private void visitFunctionCallNode(FunctionCall node) {
        int paramCount = 0;
        for (ASTNode actualParameterNode : node.actualParameterNodes) {
            visit(actualParameterNode);
            emit("  push %rax");
            paramCount++;
        }
        for (int count = paramCount; count > 0; count--) {
            emit("  pop %{0}", PARAMETER_REGISTERS[count - 1]);
        }

        emit("  mov $0, %rax");
        emit("  call {0}", node.functionName);
    }

    // 遍历函数定义节点
    private void visitFunctionDefinitionNode(FunctionDefinition node) {
        // 初始化每个函数的栈偏移量
        Offset.sum = 0;
        emit("  .text");
        emit("  .globl {0}", node.functionName);
        emit("{0}:", node.functionName);
        // 函数开始时执行的汇编代码
        emit("  push %rbp");
        emit("  mov %rsp, %rbp");
        emit("  sub ${0}, %rsp", alignTo(node.offset, 16));

        int i = 0;
        for (ASTNode formalParameter : node.formalParameters) {
            emit("  mov %{0}, {1}(%rbp)", PARAMETER_REGISTERS[i], ((FormalParameter) formalParameter).parameterSymbol.offset);
            i++;
        }

        // 遍历函数体
        visit(node.block);
        emit(".{0}.return:", node.functionName);

        // 函数结束时执行的汇编代码
        emit("  mov %rbp, %rsp");
        emit("  pop %rbp");
        emit("  ret");
    }
}
