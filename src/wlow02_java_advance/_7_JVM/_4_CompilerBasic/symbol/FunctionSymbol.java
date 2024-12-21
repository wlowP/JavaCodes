package wlow02_java_advance._7_JVM._4_CompilerBasic.symbol;

import wlow02_java_advance._7_JVM._4_CompilerBasic.ASTNode.ASTNode;

import java.util.ArrayList;
import java.util.List;

public class FunctionSymbol extends Symbol{
    // 函数的形参列表
    public List<ParameterSymbol> formalParameters = new ArrayList<>();
    // 函数的代码块节点
    public ASTNode blockNode;

    public FunctionSymbol(String name, List<ParameterSymbol> formalParameters, ASTNode blockNode) {
        super(name, null);
        this.formalParameters = formalParameters;
        this.blockNode = blockNode;
    }
}
