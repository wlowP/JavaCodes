package wlow02_java_advance._7_JVM._4_CompilerBasic.exception;

import wlow02_java_advance._7_JVM._4_CompilerBasic.Token;

public class SemanticAnalyzerException extends CompilerException {
    public SemanticAnalyzerException(String message, Token token) {
        super(message, token);
    }

    public SemanticAnalyzerException(String message) {
        super(message, false);
    }
}
