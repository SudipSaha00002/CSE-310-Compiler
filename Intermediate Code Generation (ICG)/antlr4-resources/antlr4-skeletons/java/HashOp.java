

import java.util.*;


public class HashOp {
    private final int bucketSize;
    private final Map<Integer, List<SymbolInfo>> hashBuckets;
    
    public HashOp(int bucketSize) {
        this.bucketSize = bucketSize;
        this.hashBuckets = new HashMap<>();
        
       
        for (int i = 0; i < bucketSize; i++) {
            hashBuckets.put(i, new ArrayList<>());
        }
    }
    

    public void addSymbol(SymbolInfo symbol) {
        int bucket = HashFunc.sdbmHash(symbol.getName(), bucketSize);
        hashBuckets.get(bucket).add(symbol);
    }
    

    public boolean removeSymbol(SymbolInfo symbol) {
        int bucket = HashFunc.sdbmHash(symbol.getName(), bucketSize);
        return hashBuckets.get(bucket).remove(symbol);
    }
    

    public SymbolInfo lookup(String name) {
        int bucket = HashFunc.sdbmHash(name, bucketSize);
        List<SymbolInfo> bucketSymbols = hashBuckets.get(bucket);
        

        for (int i = bucketSymbols.size() - 1; i >= 0; i--) {
            SymbolInfo symbol = bucketSymbols.get(i);
            if (symbol.getName().equals(name)) {
                return symbol;
            }
        }
        return null;
    }
    

    public List<SymbolInfo> getSymbolsInBucket(int bucketIndex) {
        if (bucketIndex >= 0 && bucketIndex < bucketSize) {
            return new ArrayList<>(hashBuckets.get(bucketIndex));
        }
        return new ArrayList<>();
    }
    

    public Map<Integer, Integer> getBucketDistribution() {
        Map<Integer, Integer> distribution = new HashMap<>();
        for (int i = 0; i < bucketSize; i++) {
            distribution.put(i, hashBuckets.get(i).size());
        }
        return distribution;
    } 
 
    
 
    public void clear() {
        for (List<SymbolInfo> bucket : hashBuckets.values()) {
            bucket.clear();
        }
    }
    
   

}