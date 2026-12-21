class Solution {
    public int passThePillow(int n, int time) {
        int p = 1, v = 1;
        for(int i = 0; i < time;i++){
            if(p==n) v = -1;
            if(p==1) v = 1;
            p += v;
        }
        return p;
    }
}