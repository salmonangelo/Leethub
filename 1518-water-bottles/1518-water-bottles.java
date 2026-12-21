class Solution {
    public int numWaterBottles(int numBottles, int numExchange) {
        int ans = numBottles;
        int emptyBottles = numBottles;
        while(emptyBottles >= numExchange){
            ans += emptyBottles/numExchange;
            // System.out.println(ans);
            emptyBottles = emptyBottles/numExchange + emptyBottles%numExchange;
        }
        return ans;
    }
}