

import java.util.List;


public class SymbolInfo {
   
    public final String name;
    public final String dataType;
    public final boolean globalScope;
    public final boolean isFunc;
    public final List<String> paramTypes;
    public final boolean isArr;
    public final int arrayLength;
    public final int memoryStack;

    private SymbolInfo(String name, String dataType, boolean globalScope, int memoryStack,
                  boolean isFunc, List<String> paramTypes, 
                  boolean isArr, int arrayLength) {
        this.name = name;
        this.dataType = dataType;
        this.globalScope = globalScope;
        this.memoryStack = memoryStack;
        this.isFunc = isFunc;
        this.paramTypes = paramTypes;
        this.isArr = isArr;
        this.arrayLength = arrayLength;
    }

   
    public static SymbolInfo createVariable(String name, String dataType, boolean globalScope, int memoryStack) {
        return new SymbolInfo(name, dataType, globalScope, memoryStack, false, null, false, 0);
    }

    public static SymbolInfo createArray(String name, String dataType, boolean globalScope, int memoryStack, int arrayLength) {
        return new SymbolInfo(name, dataType, globalScope, memoryStack, false, null, true, arrayLength);
    }

    public static SymbolInfo createFunction(String name, String dataType, boolean globalScope, int memoryStack, List<String> paramTypes) {
        return new SymbolInfo(name, dataType, globalScope, memoryStack, true, paramTypes, false, 0);
    }


    public String getName() {
        return name;
    }

    public String getType() {
        return dataType;
    }

    public boolean globalScope() {
        return globalScope;
    }

    public boolean isFunction() {
        return isFunc;
    }

    public List<String> getParameterTypeList() {
        return paramTypes;
    }

    public boolean isArr() {
        return isArr;
    }

    public int getArraySize() {
        return arrayLength;
    }

    public int getOffset() {
        return memoryStack;
    }



    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        SymbolInfo symbol = (SymbolInfo) obj;
        return name.equals(symbol.name) && 
               dataType.equals(symbol.dataType) &&
               globalScope == symbol.globalScope &&
               memoryStack == symbol.memoryStack;
    }

    @Override
    public int hashCode() {
        return name.hashCode() * 31 + dataType.hashCode();
    }
}