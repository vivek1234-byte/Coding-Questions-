class ship { // LeetCode 1011. Capacity To Ship Packages Within D Days
    public int shipWithinDays(int[] weights, int days) {
        int sum = 0;
        int max = 0;
        for(int i = 0;i<weights.length;i++){
            sum+=weights[i];
            max = Math.max(max,weights[i]);
        }
        int l = max;
        int r = sum;
        int ans = sum;
        while(l<=r){
            int mid = l+(r-l)/2;
            if (canShip(weights, days, mid)) {
                ans = mid;
                r = mid - 1;    
            } else {
                l = mid + 1;
            }
        }
        return ans;
    }

    private boolean canShip(int[] weights, int days, int capacity) {
        int dayCount = 1, currLoad = 0;
        for (int i = 0;i<weights.length;i++) {
            if (currLoad + weights[i] > capacity) { // need a new day
                dayCount++;
                currLoad = 0;
            }
            currLoad += weights[i]; // add weight to current day
            if (dayCount > days) return false;
        }
        return true;
        }
    }