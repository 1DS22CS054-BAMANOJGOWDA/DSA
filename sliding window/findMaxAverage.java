public double findMaxAverage(int[] nums, int k) {
    // Step 1: build first window
    double sum = 0;
    for (int i = 0; i < k; i++) {
        sum += nums[i];
    }
    double maxSum = sum;

    // Step 2: slide window
    for (int i = k; i < nums.length; i++) {
        sum += nums[i];       // add new right element
        sum -= nums[i - k];   // remove old left element
        maxSum = Math.max(maxSum, sum);
    }

    return maxSum / k;
}

/*
Complexity
TimeO(n) — single pass after initial window
SpaceO(1) — only a few variables, no extra structures
Pattern Card — Sliding Window (Updated)
Trigger: "subarray of size k", "average", "maximum average"
*/
