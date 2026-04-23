class Solution {
    public int maxArea(int[] height) {
        int left = 0;
        int right = height.length-1;
        int maxWater = 0;

        while(left < right){
            int area = (right - left) * Math.min(height[left],height[right]);

            maxWater = Math.max(maxWater,area);

            if(height[left] < height[right]){
                left++;
            }else{
                right--;
            }
        }
        return maxWater;
    }
}

/*
📊 Complexity Analysis
ComplexityReason
TimeO(n)Single pass, each element visited once
SpaceO(1)Only 3 variables used, no extra structure


🔍 How to Identify This Problem
Look for these signals in the problem statement:
SignalExample from this problemArray of heights / lengthsheight = [1,8,6,2,5,4,8,3,7]Find maximum area / volume"most water"Two elements forming a boundaryLeft wall + right wallNo sorting neededWork with original positions

You always move the SHORTER wall because:

- Area is bottlenecked by the shorter side
- Moving the taller side → width decreases, height cap stays same → never better
- Moving the shorter side → width decreases BUT height cap might increase → possibly better

This greedy choice is why Two Pointers works here.

PATTERN: Two Pointers
TRIGGER WORDS: sorted array, pair, palindrome, 
               container, maximize/minimize between two indices

THREE FLAVOURS YOU NOW KNOW:
1. Sum based     → move based on sum vs target      (Two Sum II)
2. Skip based    → skip invalid characters           (Valid Palindrome)  
3. Greedy based  → move the weaker/shorter pointer   (Container With Most Water)

KEY JAVA TOOLS:
→ Math.min() / Math.max()
→ Character.isLetterOrDigit()
→ Character.toLowerCase()
→ while (left < right) as outer loop always


*/