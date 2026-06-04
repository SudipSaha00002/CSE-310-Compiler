

import java.util.*;


public class ScopeTable {
    private final Stack<HashMap<String, SymbolInfo>> scopes;
    private int stackDisplacement;
    
    public ScopeTable() {
        this.scopes = new Stack<>();
        this.stackDisplacement = 0;
    }

    public void enterScope() {
        scopes.push(new HashMap<>());
        stackDisplacement = 0;
    }
    

    public Collection<SymbolInfo> exitScope() {
        if (scopes.isEmpty()) {
            return Collections.emptyList();
        }
        
        HashMap<String, SymbolInfo> exitingScope = scopes.pop();
        stackDisplacement = 0;
        return exitingScope.values();
    }
    

    public void addToCurrentScope(String name, SymbolInfo symbol) {
        if (!scopes.isEmpty()) {
            scopes.peek().put(name, symbol);
        }
    }
    

    public int allocateStackSpace(boolean isArray, int arraySize) {
        int size = isArray ? arraySize * 2 : 2;
        stackDisplacement -= size;
        return stackDisplacement;
    }
    

    public SymbolInfo lookupInScopes(String name) {
        for (int i = scopes.size() - 1; i >= 0; i--) {
            SymbolInfo symbol = scopes.get(i).get(name);
            if (symbol != null) {
                return symbol;
            }
        }
        return null;
    }
    

    public boolean isInScope() {
        return !scopes.isEmpty();
    }
    

    public int getScopeDepth() {
        return scopes.size();
    }
    

    public int getCurrentStackDisplacement() {
        return stackDisplacement;
    }
   
    public Map<String, SymbolInfo> getCurrentScopeSymbols() {
        if (scopes.isEmpty()) {
            return Collections.emptyMap();
        }
        return new HashMap<>(scopes.peek());
    }
}