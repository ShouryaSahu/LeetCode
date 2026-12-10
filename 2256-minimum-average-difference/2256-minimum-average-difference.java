class Solution {
    public int minimumAverageDifference(int[] nums) {
        long sum = 0;
        for(int n: nums){
            sum += n;
        }

        int n = nums.length;
        long leftSum = 0;
        long rightSum = sum;
        long minDiff = Integer.MAX_VALUE;
        int ans = 0;
        for(int i = 0; i < n-1 ; i++){
            leftSum += nums[i];
            rightSum -= nums[i];

            long leftAvg = leftSum / (i + 1);
            long rightAvg = rightSum / (n - i - 1);

            long diff = Math.abs(leftAvg - rightAvg);

            if (diff < minDiff) {
                minDiff = diff;
                ans = i;
            }
        }

        // for the last index rightSum = 0;
        // The average of 0 elements is considered 0.
        long diff = (leftSum + nums[n - 1]) / n;

if (diff < minDiff) {
    minDiff = diff;
    ans = n - 1;
}

        return ans;

    }
}