package wlow02_java_advance._7_JVM._4_CompilerBasic.symbol;

import java.util.HashMap;
import java.util.Map;

public class ScopedSymbolTable {
    // 符号表中的符号的map. key为符号名, value为符号对象
    private final Map<String, Symbol> symbols = new HashMap<>();
    // 作用域的名字
    public String scopeName;
    // 作用域的层级
    public int scopeLevel;
    // 作用域的父作用域
    public ScopedSymbolTable enclosingScope;

    public ScopedSymbolTable(String scopeName, int scopeLevel, ScopedSymbolTable enclosingScope) {
        this.scopeName = scopeName;
        this.scopeLevel = scopeLevel;
        this.enclosingScope = enclosingScope;
    }

    // 向符号表中添加符号
    public void insert(Symbol symbol) {
        symbols.put(symbol.name, symbol);
    }

    // 在符号表(当前作用域)中查找符号, currentScopeOnly为true时只在当前作用域查找, 否则递归查找上一级作用域
    public Symbol lookup(String name, boolean currentScopeOnly) {
        // symbol可能为null
        Symbol symbol = symbols.get(name);
        if (symbol != null) {
            return symbol;
        }
        if (currentScopeOnly) {
            return null;
        }

        // 递归查找上一级的作用域
        if (enclosingScope != null) {
            return enclosingScope.lookup(name, false);
        }

        return null;
    }
}
