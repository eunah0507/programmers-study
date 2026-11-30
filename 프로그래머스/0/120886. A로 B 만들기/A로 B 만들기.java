class Solution {
    public int solution(String before, String after) {
        int[] count = new int[26];

        for (int i = 0; i < before.length(); i++) {
            count[before.charAt(i) - 'a']++;
            count[after.charAt(i) - 'a']--;
        }

        for (int n : count) {
            if (n != 0) {
                return 0;
            }
        }

        return 1;
    }
}