package wlow02_java_advance._7_JVM._4_CompilerBasic.exception;

public class ParserException extends CompilerException {
    public ParserException(String message, boolean showPosition) {
        super(message, showPosition);
    }
}
