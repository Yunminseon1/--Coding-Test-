class Solution {
    public int solution(int[] array, int n) {
        int answer = array[0];
        int minDiff = Math.abs(array[0] - n);

        for (int i = 1; i < array.length; i++) {
            int num = array[i];
            int diff = Math.abs(num - n);

            if (diff < minDiff || (diff == minDiff && num < answer)) {
                minDiff = diff;
                answer = num;
            }
        }

        return answer;
    }
}
