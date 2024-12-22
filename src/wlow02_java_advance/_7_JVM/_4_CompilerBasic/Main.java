package wlow02_java_advance._7_JVM._4_CompilerBasic;

import wlow02_java_advance._7_JVM._4_CompilerBasic.ASTNode.ASTNode;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;

public class Main {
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

        // lexer.readTokens();
        // List<Token> allToken = lexer.getTokens();
        // allToken.forEach(token -> System.out.printf("%s: %s (%d %d, %d)\n", token.value, token.type, token.line, token.column, token.length));
        // System.out.println("total: " + allToken.size());

        Parser parser = new Parser(lexer);
        List<ASTNode> ASTTrees = parser.parse();
        // System.out.println("ASTTrees = " + ASTTrees);

        SemanticAnalyzer semanticAnalyzer = new SemanticAnalyzer(true);
        semanticAnalyzer.semanticAnalyze(ASTTrees);

        CodeGenerator codeGenerator = new CodeGenerator();
        codeGenerator.codeGenerate(ASTTrees);
    }
}
