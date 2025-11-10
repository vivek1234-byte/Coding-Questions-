class koko { //Question link: https://leetcode.com/problems/koko-eating-bananas/  leetcode 875
    public static boolean isposs(int[] piles,int val,int h){
        long sum = 0;
        for(int i = 0;i<piles.length;i++){
            sum+=Math.ceil((double)piles[i]/(val));  //used ceil function to round up the division result
        }

        return (sum<=h);
    }
    public int minEatingSpeed(int[] piles, int h) {
        int max = -1;
        for(int i= 0;i<piles.length;i++){
            max = Math.max(max,piles[i]); //finding the maximum pile size
        }
        int s= 1;
        int e = max;
        int ans = -1;
        while(s<=e){
            int mid = s+(e-s)/2;
            if(isposs(piles,mid,h)){ //checking if mid is a possible eating speed
                ans = mid;
                e = mid-1;
            }
            else{
                s = mid+1;
            }
        }
        return ans;
    }
}