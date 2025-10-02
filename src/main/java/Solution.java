class Solution {
    public int maxBottlesDrunk(int numBottles, int numExchange) {
        int res = numBottles;
        int left = numBottles;
        while (left >= numExchange) {
            res++;
            left = left - numExchange + 1;
            numExchange++;
        }

        return res;
    }
}
