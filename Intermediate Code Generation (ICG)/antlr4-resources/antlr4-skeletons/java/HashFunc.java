public final class HashFunc {
    
    private HashFunc() {
     
    }
    

    public static int sdbmHash(String str, int bucketSize) {
        if (str == null || str.isEmpty()) {
            return 0;
        }
        
        long hash = 0;
        for (char c : str.toCharArray()) {
            hash = c + (hash << 6) + (hash << 16) - hash;
        }
        return (int) (Math.abs(hash) % bucketSize);
    }
    
}