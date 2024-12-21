package wlow02_java_advance._7_JVM._4_CompilerBasic;

import wlow02_java_advance._7_JVM._4_CompilerBasic.ASTNode.ASTNode;
import wlow02_java_advance._7_JVM._4_CompilerBasic.exception.SemanticAnalyzerException;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/*
* 用于遍历AST的遍历器. 作为基类
* */
public class NodeVisitor {
    Map<String, Method> visitMethods = new HashMap<>();

    public NodeVisitor() {
        // 初始化visitMethods, 记录所有visit...Node方法
        for (Method method : this.getClass().getDeclaredMethods()) {
            if (method.getName().startsWith("visit")) {
                method.setAccessible(true);
                visitMethods.put(method.getName(), method);
            }
        }
    }


    /**
     * 遍历器的入口方法. 通过反射获取形参的类型并调用visit...Node方法
     * @param node 当前遍历到的AST节点
     */
    public void visit(ASTNode node) {
        String methodName;
        Method method;
        try {
            methodName = "visit" + node.getClass().getSimpleName() + "Node";
            method = visitMethods.get(methodName);
            if (method == null) {
                System.err.println("未处理的节点类型: " + node.getClass().getSimpleName());
                return;
            }
            method.invoke(this, node);
        } catch (Exception e) {
            // System.err.println("遍历节点时出现异常: " + e.getClass());
            e.printStackTrace();
        }
    }

    protected void error(String message, Token token) {
        throw new SemanticAnalyzerException(message, token);
    }

    /**
     * 将ASTNode转换为具体的节点类型
     * @param node 要转换的ASTNode
     * @return 转换后的节点类型, 若转换失败则返回null
     * @param <T> 期望的节点类型
     */
    protected static <T> T castNode(ASTNode node) {
        try {
            return (T) node;
        } catch (ClassCastException e) {
            throw new SemanticAnalyzerException("节点类型转换失败: " + e.getMessage());
        }
    }
}
