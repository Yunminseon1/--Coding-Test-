class Solution {
    public int solution(int[] array, int n) {
        // 1.
        int answer = array[0];
        // 2.
        int minDiff = Math.abs(array[0] - n);
        // 3.
        for (int i = 1; i < array.length; i++) {
            int num = array[i];
            int diff = Math.abs(num - n);
        // 4.
            if (diff < minDiff || (diff == minDiff && num < answer)) {
                minDiff = diff;
                answer = num;
            }
        }

        return answer;
    }
}
