public class JumpGame2 {
    public static int jump(int[] nums) {
        int n = nums.length;
        if(n <= 1) return 0;
        if(nums[0] == 0) return -1;
        int jumps = 0;
        int currEnd = 0;
        int farthest = 0;
        for(int i = 0; i < n-1; i++){
            farthest = Math.max(farthest,i+nums[i]);

            if(currEnd == i){
                if(currEnd == farthest) return -1;
                jumps++;
                currEnd = farthest;
                if(currEnd >= n-1) return jumps;
            }
        }
        if(currEnd >= n-1) return jumps;
        return -1;
    }

}
