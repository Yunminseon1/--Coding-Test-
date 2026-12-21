class Solution {
    public String[] solution(String my_str, int n) {
        // 전체 문자열 길이 저장
        int len = my_str.length();
        
        // 결과 배열의 크기 계산 
        int size = (len + n - 1) / n;
    
        // 계산된 크기만큼의 결과를 담을 문자열 배열 생성 
        String[] answer = new String[size];

        for (int i = 0; i < size; i++) {
            int start = i * n;
            int end = Math.min(start + n, len);
            answer[i] = my_str.substring(start, end);
        }
        return answer;
    }
}
