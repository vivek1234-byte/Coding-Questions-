// This code is leetcode question 31 next permutation 
import java.util.*;
class nextPerm {
    public void nextPermutation(int[] nums) {
        int pi = -1;
        for(int i = nums.length-2;i>=0;i--){
            if(nums[i]<nums[i+1]){
                pi = i;
                break;
            }
        }
        if(pi == -1){
            Arrays.sort(nums);
            return;
        }
        for(int i = nums.length-1;i>pi;i--){
            if(nums[i]>nums[pi]){
                int temp = nums[i];
                nums[i] = nums[pi];
                nums[pi] = temp;
                break;
            }
        }
        int i = pi+1, j = nums.length-1;
        while(i<j){
            int tut = nums[i];
            nums[i] = nums[j];
            nums[j] = tut;
            i++;
            j--;
        }
    }
}

