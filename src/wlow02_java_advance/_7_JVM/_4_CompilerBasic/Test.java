package wlow02_java_advance._7_JVM._4_CompilerBasic;

import wlow02_java_advance._7_JVM._4_CompilerBasic.ASTNode.*;

public class Test {
    public static void main(String[] args) {
        SemanticAnalyzer semanticAnalyzer = new SemanticAnalyzer(true);

        ASTNode[] nodes = {
            new UnaryOp(new Token(TokenType.IDENTIFIER, "abc", 1, 1, 0), null),
            new Return(null, null, "name of ret"),
            new FunctionDefinition(null, "func", null, null)
        };

        for (ASTNode node : nodes) {
            semanticAnalyzer.visit(node);
        }
    }

}
