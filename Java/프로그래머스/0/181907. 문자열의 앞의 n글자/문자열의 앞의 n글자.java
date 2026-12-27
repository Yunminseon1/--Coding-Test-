class Solution {
    public String solution(String my_string, int n) {
        if (n == my_string.length()) {
            return my_string;
        }
        
        return my_string.substring(0, n);
    }
}
