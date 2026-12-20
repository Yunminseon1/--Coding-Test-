class Solution {
    public int solution(String s) {
        int answer = 0;
        int prev = 0;
        int i = 0;
        int n = s.length();
        
        while(i < n){
            char c = s.charAt(i);
            
            if(c == ' '){
                i++;
            } else if(c == 'Z'){
                answer -= prev;
                i++;
            } else {
                int sign = 1;
                if(c == '-'){
                    sign = -1;
                    i++;
                }
                
                int num = 0;
                while(i < n){
                    char digit = s.charAt(i);
                    if(digit < '0'|| digit > '9')break;
                    num = num * 10 + (digit -'0');
                    i++;
                }
                
                prev = num * sign;
                answer += prev;
            }
        }
        return answer;
    }
}