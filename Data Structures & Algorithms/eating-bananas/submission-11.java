class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int left=1;
        int right=piles[0];
        for(int p:piles){
            right=Math.max(right,p);
        }
        while(left<right){
            int mid= left+(right-left)/2;
            if(isPossible(piles,h,mid)){
                right=mid;
            }
            else{
                left=mid+1;
            }
        }
        return left;
    }
    public boolean isPossible(int[] piles, int h, int mid){
        int banana=0;
        for(int b:piles){
            banana+=b/mid;
            if(b%mid!=0){
                banana++;
            }
        }
        if(banana<=h){
            return true;
        }
        return false;
    }

}
