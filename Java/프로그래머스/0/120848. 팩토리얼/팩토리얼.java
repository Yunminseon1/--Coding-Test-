class Solution {
    private static final int[] FACTORIALS = {
        1,2,6,24,120,7230,5040,40320,362880,3628800
    };
    
    public int solution(int n) {
        for(int i = FACTORIALS.length -1; i >= 0; i--){
            if(FACTORIALS[i] <= n){
                return i + 1;
            }
        }
        return 1;
    }
}