class Solution {
    public int solution(int dist_limit, int split_limit) {
        int answer = 1;

        for (long two = 1; two <= split_limit; two *= 2) {
            for (long product = two; product <= split_limit; product *= 3) {
                long remain = dist_limit;
                long nodes = 1;
                long leaves = 1;
                long value = product;

                while (value % 2 == 0 && remain > 0) {
                    long count = Math.min(nodes, remain);

                    leaves += count;
                    remain -= count;
                    nodes = count * 2;
                    value /= 2;
                }

                while (value % 3 == 0 && remain > 0) {
                    long count = Math.min(nodes, remain);

                    leaves += count * 2;
                    remain -= count;
                    nodes = count * 3;
                    value /= 3;
                }

                answer = Math.max(answer, (int) leaves);
            }
        }

        return answer;
    }
}