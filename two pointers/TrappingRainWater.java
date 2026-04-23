/*
🔴 Approach 1 — Brute Force
Idea: For every index, scan left and right to find max walls
*/
public int trap(int[] height) {
    int n = height.length;
    int totalWater = 0;

    for (int i = 0; i < n; i++) {
        int leftMax = 0, rightMax = 0;

        // find max on left including i
        for (int l = 0; l <= i; l++)
            leftMax = Math.max(leftMax, height[l]);

        // find max on right including i
        for (int r = i; r < n; r++)
            rightMax = Math.max(rightMax, height[r]);

        totalWater += Math.max(0, Math.min(leftMax, rightMax) - height[i]);
    }
    return totalWater;
}

/*
Complexity
TimeO(n²) — nested loops 
SpaceO(1) — no extra space
*/

/*
🟡 Approach 2 — Precompute Arrays (Your Solution!)
Idea: Precompute leftMax and rightMax arrays, then single pass
*/

public int trap(int[] height) {
    int n = height.length;
    int[] leftMax = new int[n];
    int[] rightMax = new int[n];
    int totalWater = 0;

    // fill leftMax left to right
    leftMax[0] = height[0];
    for (int i = 1; i < n; i++)
        leftMax[i] = Math.max(leftMax[i - 1], height[i]);

    // fill rightMax right to left
    rightMax[n - 1] = height[n - 1];
    for (int i = n - 2; i >= 0; i--)
        rightMax[i] = Math.max(rightMax[i + 1], height[i]);

    // calculate total water
    for (int i = 0; i < n; i++)
        totalWater += Math.max(0, Math.min(leftMax[i], rightMax[i]) - height[i]);

    return totalWater;
}

/*
Complexity
TimeO(n) — three passes of the array
SpaceO(n) — two extra arrays of size n
*/

/*
🟢 Approach 3 — Two Pointers (Optimal — Your Solution!)
Idea: Use two pointers from both ends, move the shorter wall inward
*/

public int trap(int[] height) {
    int left = 0, right = height.length - 1;
    int leftMax = 0, rightMax = 0;
    int totalWater = 0;

    while (left < right) {
        if (height[left] < height[right]) {
            leftMax = Math.max(leftMax, height[left]);
            totalWater += leftMax - height[left++];
        } else {
            rightMax = Math.max(rightMax, height[right]);
            totalWater += rightMax - height[right--];
        }
    }
    return totalWater;
}

/*
Complexity
TimeO(n) — single pass with two pointers
SpaceO(1) — only a few variables, no extra arrays
*/