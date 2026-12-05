class Solution {
    public String solution(String s) {
        int len = s.length();
        return s.substring((len - 1)>> 1, (len >> 1)+1);
    }
}