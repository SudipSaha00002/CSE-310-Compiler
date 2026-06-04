

import java.util.*;


public class SymbolTable {
    private static final int BUCKET_SIZE = 7;
    
    private final Map<String, SymbolInfo> globalScope;
    private final ScopeTable scopeTable;
    private final HashOp hashOp;
    
  
    public final Stack<HashMap<String, SymbolInfo>> scopes;
    

    public SymbolTable() {
        this(BUCKET_SIZE);
    }
    
  
    public SymbolTable(int bucketSize) {
        this.globalScope = new HashMap<>();
        this.scopeTable = new ScopeTable();
        this.hashOp = new HashOp(bucketSize);
        
        
        this.scopes = new Stack<>();
    }
    

    public void enterScope() {
        scopeTable.enterScope();
        
        scopes.push(new HashMap<>());
    }
    

    public void exitScope() {
        Collection<SymbolInfo> exitingSymbols = scopeTable.exitScope();
        
        for (SymbolInfo symbol : exitingSymbols) {
            hashOp.removeSymbol(symbol);
        }
    
        if (!scopes.isEmpty()) {
            scopes.pop();
        }
    }
    
 
    public void insertGlobalvar(String name, String type, boolean isArray, int arraySize) {
        SymbolInfo symbol = isArray ? 
            SymbolInfo.createArray(name, type, true, 0, arraySize) :
            SymbolInfo.createVariable(name, type, true, 0);
            
        globalScope.put(name, symbol);
        hashOp.addSymbol(symbol);
    }
    

    public void insertLocalVar(String name, String type, boolean isArray, int arraySize) {
        int offset = scopeTable.allocateStackSpace(isArray, arraySize);
        
        SymbolInfo symbol = isArray ? 
            SymbolInfo.createArray(name, type, false, offset, arraySize) :
            SymbolInfo.createVariable(name, type, false, offset);
        
        if (scopeTable.isInScope()) {
            scopeTable.addToCurrentScope(name, symbol);
            hashOp.addSymbol(symbol);
       
            if (!scopes.isEmpty()) {
                scopes.peek().put(name, symbol);
            }
        }
    }

    public SymbolInfo lookup(String name) {
        
        SymbolInfo symbol = scopeTable.lookupInScopes(name);
        if (symbol != null) {
            return symbol;
        }
        
       
        return globalScope.get(name);
    }
    

    public SymbolInfo lookupGlobal(String name) {
        return globalScope.get(name);
    }
    

    public SymbolInfo lookupByHash(String name) {
        return hashOp.lookup(name);
    }
    

    public List<SymbolInfo> listSymbols() {
        return new ArrayList<>(globalScope.values());
    }
    

    public List<SymbolInfo> getSymbolsInBucket(int bucketIndex) {
        return hashOp.getSymbolsInBucket(bucketIndex);
    }
    

    public Map<Integer, Integer> getBucketDistribution() {
        return hashOp.getBucketDistribution();
    }


    public int getScopeDepth() {
        return scopeTable.getScopeDepth();
    }
    
 
    public Map<String, SymbolInfo> getCurrentScopeSymbols() {
        return scopeTable.getCurrentScopeSymbols();
    }
 
    public void clear() {
        globalScope.clear();
        while (scopeTable.isInScope()) {
            scopeTable.exitScope();
        }
        hashOp.clear();
        scopes.clear(); 
    }
    
 
}